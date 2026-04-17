package com.Project.E_Commerce.Model.DTO;

import java.util.List;

public record OrderRequest(
        String userName,
        String email,
        List<OrderItemRequest> items
) {
}
