package com.ecommerce.project.dto;

import lombok.Data;

import java.time.LocalDateTime;


@Data
public class OrderResponse {
    private  Long orderId;

    private LocalDateTime orderDate;

    private Double totalAmount;

    private String orderStatus;

    private String paymentMethod;

    private String shippingAddress;

}
