package org.example.realsteel.entity.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderUpdateRequest {
    private String status; // NEW, PAID, SHIPPED, CANCELED
    private List<OrderItemUpdateRequest> items; // опционально, если хотим менять кол-во
}
