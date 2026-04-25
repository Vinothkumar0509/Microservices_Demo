package com.mentorhints.microserive.order_service.order_service.repository;

import com.mentorhints.microserive.order_service.order_service.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
