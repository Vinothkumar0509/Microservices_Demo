package com.mentorhints.microserive.order_service.order_service.bean;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class OrderRequest {

    private UUID id;
    private UUID orderId;
    private String productName;
    private Integer qty;
    private double totalPrice;
}
