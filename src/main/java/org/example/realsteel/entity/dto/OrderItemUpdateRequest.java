package org.example.realsteel.entity.dto;

import lombok.Data;

@Data
public class OrderItemUpdateRequest {
    private Long productId;
    private int quantity;
}
