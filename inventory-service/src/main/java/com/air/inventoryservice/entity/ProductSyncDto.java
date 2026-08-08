package com.air.inventoryservice.entity;

import lombok.Data;

@Data
public class ProductSyncDto {
    private String productId;
    private Integer initialQuantity;

    public ProductSyncDto() {}
    public ProductSyncDto(String productId, Integer initialQuantity) {
        this.productId = productId;
        this.initialQuantity = initialQuantity;
    }
}
