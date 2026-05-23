package com.air.orderservice.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.List;


@Data
@Builder
public class OrderResponseVO {

    private Long timeStamp;
    private String message;
    private List<String> errors;
    private Orders order;

}
