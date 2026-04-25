package com.mentorhints.microserive.order_service.order_service.controller;

import com.mentorhints.microserive.order_service.order_service.bean.OrderRequest;
import com.mentorhints.microserive.order_service.order_service.model.Order;
import com.mentorhints.microserive.order_service.order_service.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    public OrderService orderService;
    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/save")
    public Order save(@RequestBody OrderRequest request) {
        return orderService.save(request);
    }

    @GetMapping
    public List<Order> orders()
    {
        return orderService.getAllOrders();
    }
}
