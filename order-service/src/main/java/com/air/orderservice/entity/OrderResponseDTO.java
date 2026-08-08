package com.air.orderservice.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;


@Data
@Builder
public class OrderResponseDTO {

    private String orderId;
    private Map<String, ProdDetailsReq> items;
    private Long timeStamp;
    private Double totalAmount;
    private OrderStatus orderStatus;
    private PaymentStatus paymentStatus;

}
