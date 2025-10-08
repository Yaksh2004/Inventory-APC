package com.example.orderservice.service;


import com.example.orderservice.DTO.InventoryResponse;
import com.example.orderservice.DTO.ProductResponse;
import com.example.orderservice.entity.Order;
import com.example.orderservice.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final RestTemplate restTemplate;

    public OrderService(OrderRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public Order placeOrder(Long productId, Integer quantity) {
        ProductResponse product;
        try {
            product = restTemplate.getForObject(
                    "http://localhost:8081/products/" + productId,
                    ProductResponse.class
            );
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Product not found with id " + productId
            );
        }

        InventoryResponse inventory;
        try {
            inventory = restTemplate.getForObject(
                    "http://localhost:8082/inventory/" + productId,
                    InventoryResponse.class
            );
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No inventory found for productId " + productId
            );
        }

        if (inventory.getAvailableQuantity() < quantity) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Not enough stock available"
            );
        }

        restTemplate.put(
                "http://localhost:8082/inventory/" + productId + "/reduce?quantity=" + quantity,
                null
        );

        Order order = new Order();
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setTotalPrice(product.getPrice() * quantity);
        order.setOrderDate(LocalDateTime.now());

        return repo.save(order);
    }

    public List<Order> getOrders() {
        return repo.findAll();
    }
}
