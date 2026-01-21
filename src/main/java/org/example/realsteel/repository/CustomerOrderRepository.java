package org.example.realsteel.repository;


import org.example.realsteel.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerOrderRepository extends JpaRepository<Order, Long> {
}
