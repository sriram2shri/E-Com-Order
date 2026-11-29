package com.example.ecom_order_service.Dto;

public record OrderCreatedEvent(
    Long productId,
    Long orderId,
    Long customerId,
    int quantity
) {
    
}
