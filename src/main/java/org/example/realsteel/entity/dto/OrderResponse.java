package org.example.realsteel.entity.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private String status;
    private LocalDateTime createdAt;
    private List<OrderItemResponse> items;

    private double totalPrice; // вот сюда будем складывать
}
