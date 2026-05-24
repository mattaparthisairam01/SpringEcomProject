package com.project.SpringEcom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {}
