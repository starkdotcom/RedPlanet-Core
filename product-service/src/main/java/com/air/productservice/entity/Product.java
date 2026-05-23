package com.air.productservice.entity;



import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
//import lombok.Data;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.annotation.Id;

import java.util.Map;

@Document(collection = "products")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
     @Field(name="prodId")
    String prodId;

    @NotNull
    @Field(name="prodName")
    private String prodName;

    @NotNull
    @Field(name="category")
    private String category;

    @NotNull
    @Field(name="price")
    private Double price;

//    @NotNull
    @Field(name="attributes")
    private Map<String, Object> attributes;

    public void setPrice(Double price) {
        if(price<0){
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

//    public void setAttributes(Map<String, Object> attributes) {
////        if (attributes == null) {
////            throw new IllegalArgumentException("Attributes map cannot be completely null.");
////        }
//        // You could also strip out malicious script tags or blacklisted keys here
//        this.attributes = attributes;
//    }
}
