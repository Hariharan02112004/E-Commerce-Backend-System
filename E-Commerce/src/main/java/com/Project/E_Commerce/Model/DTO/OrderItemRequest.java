package com.Project.E_Commerce.Model.DTO;



public record OrderItemRequest(
        int productId,
        int quantity
) {
}
