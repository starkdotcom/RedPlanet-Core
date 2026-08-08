package com.air.productservice.entity;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Data
    @Builder
public class ProductResponseDTO {
    private String prodId;
    private String prodName;
    private String category;
    private Double price;
    private Map<String, Object> attributes;




}
