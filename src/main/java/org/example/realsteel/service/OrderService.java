package org.example.realsteel.service;

import jakarta.persistence.criteria.Order;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.realsteel.entity.OrderItem;
import org.example.realsteel.entity.Product;
import org.example.realsteel.entity.User;
import org.example.realsteel.repository.CustomerOrderRepository;
import org.example.realsteel.repository.OrderItemRepository;
import org.example.realsteel.repository.ProductRepository;
import org.example.realsteel.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderItemRepository orderItemRepository;

    public Order createOrder(Long userId, List<Long> productIds) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);

        for (Long productId : productIds) {

            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            Optional<OrderItem> existingItem = order.getItems()
                    .stream()
                    .filter(item -> item.getProduct().getId().equals(productId))
                    .findFirst();

            if (existingItem.isPresent()) {
                existingItem.get().setQuantity(
                        existingItem.get().getQuantity() + 1
                );
            } else {
                OrderItem item = new OrderItem();
                item.setProduct(product);
                item.setQuantity(1);
                order.addItem(item); // helper из Order
            }
        }

        return orderRepository.save(order);
    }

    public Order getById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}
