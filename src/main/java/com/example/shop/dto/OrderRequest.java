package com.example.shop.dto;

import lombok.Data;

@Data
public class OrderRequest {
    private String itemsJson;   // JSON string representing order items
    private double total;       // Total order amount
}
