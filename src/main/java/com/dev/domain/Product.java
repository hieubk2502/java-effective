package com.dev.domain;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    private String productId;
    private ProductInfo productInfo;
    private Review review;
    private Inventory inventory;
}
