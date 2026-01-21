package org.example.realsteel.service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.realsteel.entity.Order;
import org.example.realsteel.entity.OrderItem;
import org.example.realsteel.entity.OrderStatus;
import org.example.realsteel.entity.Product;
import org.example.realsteel.entity.dto.*;
import org.example.realsteel.repository.CustomerOrderRepository;
import org.example.realsteel.repository.ProductRepository;
import org.example.realsteel.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public OrderResponse getOrderById(Long id) {

        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("order not found"));

        return mapToResponse(order);
    }

    public List<OrderResponse> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public OrderResponse createOrder(OrderCreateRequest request) {

        Order order = new Order();
        order.setUser(
                userRepository.findById(request.getUserId())
                        .orElseThrow(() -> new RuntimeException("User not found"))
        );

        List<OrderItem> items = new ArrayList<>();

        for (OrderItemRequest itemReq : request.getItems()) {

            // Берём продукт как managed объект
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // Проверяем наличие на складе
            if (product.getQuantity() < itemReq.getQuantity()) {
                throw new RuntimeException("Not enough stock for " + product.getName());
            }

            // Уменьшаем количество на складе
            product.setQuantity(product.getQuantity() - itemReq.getQuantity());

            // Создаём OrderItem
            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setOrder(order);

            items.add(item);
        }

        order.setItems(items);

        // Сохраняем заказ
        Order saved = orderRepository.save(order);

        return mapToResponse(saved);
    }

    // Обновление заказа (статус и/или количество товаров)
    public OrderResponse updateOrder(Long orderId, OrderUpdateRequest request) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Обновляем статус
        if (request.getStatus() != null) {
            order.setStatus(OrderStatus.valueOf(request.getStatus()));
        }

        // Обновляем количество товаров, если пришли
        if (request.getItems() != null && !request.getItems().isEmpty()) {

            for (OrderItemUpdateRequest itemReq : request.getItems()) {

                // Ищем существующий OrderItem
                OrderItem item = order.getItems().stream()
                        .filter(i -> i.getProduct().getId().equals(itemReq.getProductId()))
                        .findFirst()
                        .orElseThrow(() -> new RuntimeException("Product not in order"));

                int diff = itemReq.getQuantity() - item.getQuantity();

                // Проверяем, хватает ли товара на складе
                Product product = item.getProduct();
                if (diff > 0 && product.getQuantity() < diff) {
                    throw new RuntimeException("Not enough stock for " + product.getName());
                }

                // Уменьшаем/увеличиваем количество на складе
                product.setQuantity(product.getQuantity() - diff);

                // Меняем количество в заказе
                item.setQuantity(itemReq.getQuantity());
            }
        }

        Order saved = orderRepository.save(order);

        return mapToResponse(saved);
    }

    // Маппинг Order -> OrderResponse
    private OrderResponse mapToResponse(Order order) {
        OrderResponse response = new OrderResponse();
        response.setId(order.getId());
        response.setStatus(order.getStatus().name());
        response.setCreatedAt(order.getCreatedAt());

        List<OrderItemResponse> items = order.getItems().stream().map(i -> {
            OrderItemResponse r = new OrderItemResponse();
            r.setProductId(i.getProduct().getId());
            r.setProductName(i.getProduct().getName());
            r.setQuantity(i.getQuantity());
            r.setPrice(i.getProduct().getPrice());
            return r;
        }).toList();

        response.setItems(items);

        // Считаем общую стоимость
        double total = items.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        response.setTotalPrice(total);

        return response;
    }


}
