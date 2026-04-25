package com.mentorhints.microserive.order_service.order_service.service;

import com.mentorhints.microserive.order_service.order_service.bean.OrderRequest;
import com.mentorhints.microserive.order_service.order_service.model.Order;
import com.mentorhints.microserive.order_service.order_service.repository.OrderRepository;

import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ModelMapper mapperUtils;//utils as arun

    public OrderService(OrderRepository orderRepository, ModelMapper mapperUtils) {
        this.orderRepository = orderRepository;
        this.mapperUtils = mapperUtils;
    }

    public Order save(OrderRequest orderRequest) {
        try {
            Order order = mapperUtils.map(orderRequest, Order.class);
            return orderRepository.save(order);
        } catch (Exception e) {
            throw new RuntimeException("Order not completed");
        }
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}