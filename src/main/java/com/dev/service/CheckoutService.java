package com.dev.service;

import com.dev.domain.checkout.Cart;
import com.dev.domain.checkout.CartItem;
import com.dev.domain.checkout.CheckoutResponse;
import com.dev.domain.checkout.CheckoutStatus;
import com.dev.util.LoggerUtil;

import java.util.List;
import java.util.stream.Collectors;

import static com.dev.util.CommonUtil.stopWatch;

public class CheckoutService {

    private PriceValidatorService priceValidatorService;

    public CheckoutService(PriceValidatorService priceValidatorService) {
        this.priceValidatorService = priceValidatorService;
    }

    public CheckoutResponse checkout(Cart cart) {
        stopWatch.start();
        List<CartItem> priceValidationList = cart.getCartItemList().stream().map(cartItem -> {
            boolean isPriceInvalid = priceValidatorService.isCartItemInvalid(cartItem);
            cartItem.setExpired(isPriceInvalid);
            return cartItem;
        }).filter(CartItem::isExpired).collect(Collectors.toList());

        if (!priceValidationList.isEmpty()) {
            return new CheckoutResponse(CheckoutStatus.FAILURE, priceValidationList);
        }

        stopWatch.stop();
        LoggerUtil.log("Time: " + stopWatch.getTime());
        return new CheckoutResponse(CheckoutStatus.SUCCESS);
    }

}
