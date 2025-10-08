package com.example.orderservice.controller;

import com.example.orderservice.DTO.OrderRequest;
import com.example.orderservice.entity.Order;
import com.example.orderservice.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Order createOrder(@RequestBody OrderRequest request) {
        return service.placeOrder(request.getProductId(), request.getQuantity());
    }

    @GetMapping
    public List<Order> getOrders(){
        return service.getOrders();
    }
}
