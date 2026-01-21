package org.example.realsteel.controller;

import lombok.RequiredArgsConstructor;

import org.example.realsteel.entity.dto.OrderCreateRequest;
import org.example.realsteel.entity.dto.OrderResponse;
import org.example.realsteel.entity.dto.OrderUpdateRequest;
import org.example.realsteel.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public List<OrderResponse> getOrder() {
        return orderService.getAllOrders();
    }

    @GetMapping("{id}")
    public OrderResponse getOrder(@PathVariable("id") Long id) {
        return orderService.getOrderById(id);
    }


    @PostMapping
    public OrderResponse create(@RequestBody OrderCreateRequest request) {
        return orderService.createOrder(request);
    }

    @PutMapping("/{id}")
    public OrderResponse update(@PathVariable Long id, @RequestBody OrderUpdateRequest request) {
        return orderService.updateOrder(id, request);
    }

}

