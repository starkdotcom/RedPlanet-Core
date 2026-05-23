package com.air.orderservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.Map;

@Entity
@Table(name = "orders")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String orderId;

    @ElementCollection
    @CollectionTable(
            name = "order_items", // Name of the new automatically created table
            joinColumns = @JoinColumn(name = "order_id") // Link back to this Order
    )
    @MapKeyColumn(name = "product_id") // Column name for the Map KEY (Product ID)
    @Column(name = "quantity")         // Column name for the Map VALUE (Quantity)
    private Map<Long, Long> items;

    @Column(nullable = false)
    private Long userId;

    @Setter(lombok.AccessLevel.NONE)
    @Column(nullable = false, updatable = false)
    private Long timeStamp;

    @Column(nullable = false)
    private Double totalAmount;

    @Column(name = "order_status",nullable = false)
    private OrderStatus orderStatus;

    @Column(name="payment_status",nullable = false)
    private PaymentStatus paymentStatus;


    @PrePersist
    protected void onCreate() {
        if (this.timeStamp == null) {
            this.timeStamp = System.currentTimeMillis();
        }
    }
}
