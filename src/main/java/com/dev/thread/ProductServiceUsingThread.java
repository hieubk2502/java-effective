package com.dev.thread;

import com.dev.domain.Product;
import com.dev.domain.ProductInfo;
import com.dev.domain.Review;
import com.dev.service.ProductInfoService;
import com.dev.service.ReviewService;
import lombok.Getter;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;

import java.awt.*;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static com.dev.util.CommonUtil.stopWatch;
import static com.dev.util.LoggerUtil.log;

@Slf4j
public class ProductServiceUsingThread {

    static ExecutorService executorService = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() - 1);

    private ProductInfoService productInfoService;
    private ReviewService reviewService;

    public ProductServiceUsingThread(ProductInfoService productInfoService, ReviewService reviewService) {
        this.productInfoService = productInfoService;
        this.reviewService = reviewService;
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println(Runtime.getRuntime().availableProcessors());
        ProductInfoService productInfoService = new ProductInfoService();
        ReviewService reviewService = new ReviewService();
        ProductServiceUsingThread productService = new ProductServiceUsingThread(productInfoService, reviewService);
        String productId = "ABC123";
//        Product product = productService.retrieveProductDetails(productId);
//        log("Product is " + product);
        log("Case ExecutorService: " );

        Product product1 = productService.retrieveProductDetailsWithExecutiveService(productId);

        executorService.shutdown();
    }

    @SneakyThrows
    public Product retrieveProductDetailsWithExecutiveService(String productId) {
        stopWatch.start();

        Future<ProductInfo> productInfoFuture = executorService.submit(() -> productInfoService.retrieveProductInfo(productId));
        Future<Review> reviewFuture = executorService.submit(() -> reviewService.retrieveReviews(productId));

        ProductInfo productInfo = productInfoFuture.get();
        Review review = reviewFuture.get();
        stopWatch.stop();
        log.info("ExecutorService method: {}", stopWatch.getTime());

        return new Product(productId, productInfo, review, null);
    }


    public Product retrieveProductDetails(String productId) throws InterruptedException {
        stopWatch.start();
        ProductInfoRunnable productInfoRunnable = new ProductInfoRunnable(productId);
        Thread productInfoThread = new Thread(productInfoRunnable);

        ReviewRunnable reviewRunnable = new ReviewRunnable(productId);
        Thread reviewThread = new Thread(reviewRunnable);


        productInfoThread.start();
        reviewThread.start();

        productInfoThread.join();
        reviewThread.join();

        ProductInfo productInfo = productInfoRunnable.getProductInfo();
        Review review = reviewRunnable.getReview();


        stopWatch.stop();
        log("Total Time Taken : " + stopWatch.getTime());
        return new Product(productId, productInfo, review, null);
    }



    @Getter
    public class ProductInfoRunnable implements Runnable {

        private ProductInfo productInfo;

        private String productId;

        public ProductInfoRunnable(String productId) {
            this.productId = productId;
        }


        @Override
        public void run() {
            productInfo = productInfoService.retrieveProductInfo(productId);

        }
    }

    @Getter
    private class ReviewRunnable implements Runnable {
        private String productId;

        private Review review;

        public ReviewRunnable(String productId) {
            this.productId = productId;
        }

        @Override
        public void run() {
            review = reviewService.retrieveReviews(productId);
        }
    }


}
