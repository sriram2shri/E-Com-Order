package com.example.ecom_inventory_service.Dto;

public record OrderCreatedEvent(
    Long productId,
    int quantity
) {
    
}
