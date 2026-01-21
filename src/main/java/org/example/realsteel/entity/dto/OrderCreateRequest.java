package org.example.realsteel.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderCreateRequest {
    private Long userId;
    private List<OrderItemRequest> items;
}
