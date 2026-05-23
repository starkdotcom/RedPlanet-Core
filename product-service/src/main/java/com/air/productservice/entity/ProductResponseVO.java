package com.air.productservice.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;

    @Data
    @Builder
public class ProductResponseVO {
        private Long timeStamp;
        private String message;
        private List<String> errors;
        private Product product;



}
