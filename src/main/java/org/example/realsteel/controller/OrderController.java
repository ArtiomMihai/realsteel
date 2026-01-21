package org.example.realsteel.controller;

import org.example.realsteel.entity.CustomerOrder;
import org.example.realsteel.repository.CustomerOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final CustomerOrderRepository orderRepository;

    @Autowired
    public OrderController(CustomerOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Получить все заказы
    @GetMapping
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAll();
    }

    // Получить заказ по id
    @GetMapping("/{id}")
    public CustomerOrder getOrderById(@PathVariable Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    // Создать новый заказ
    @PostMapping
    public CustomerOrder createOrder(@RequestBody CustomerOrder order) {
        return orderRepository.save(order);
    }

    // Обновить заказ
    @PutMapping("/{id}")
    public CustomerOrder updateOrder(@PathVariable Long id, @RequestBody CustomerOrder updatedOrder) {
        CustomerOrder order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setAddress(updatedOrder.getAddress());
        order.setCardNumber(updatedOrder.getCardNumber());

        return orderRepository.save(order);
    }

    // Удалить заказ
    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable Long id) {
        orderRepository.deleteById(id);
    }
}
