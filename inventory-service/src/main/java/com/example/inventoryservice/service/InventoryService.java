package com.example.inventoryservice.service;

import com.example.inventoryservice.DTO.ProductResponse;
import com.example.inventoryservice.entity.Inventory;
import com.example.inventoryservice.repository.InventoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class InventoryService {
    private final InventoryRepository repo;
    private final RestTemplate restTemplate;

    public InventoryService(InventoryRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public Inventory save(Inventory i) {
        ProductResponse product;
        try{
            product = restTemplate.getForObject(
                    "http://localhost:8081/products/" + i.getProductId(),
                    ProductResponse.class
            );
        }catch (HttpClientErrorException e){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Product not found for productId " + i.getProductId()
            );
        }

        try{
            Inventory existing = findByProductId(i.getProductId());
            existing.setQuantity(existing.getQuantity() + i.getQuantity());
            return repo.save(existing);
        }catch (RuntimeException e){
            return repo.save(i);
        }
    }

    public Inventory update(Long productId, Inventory i) {
        Inventory existing = findByProductId(productId);
        existing.setQuantity(i.getQuantity());
        return repo.save(existing);
    }

    public List<Inventory> findAll() {
        return repo.findAll();
    }

    public Inventory findByProductId(Long pid) {
        return repo.findByProductId(pid)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Inventory not found for productId " + pid
                ));
    }

    public void deleteByProductId(Long id) {
        Inventory product = findByProductId(id);
        repo.delete(product);
    }

    public Inventory reduceStock(Long productId, Integer quantity) {
        try{
            Inventory existing = findByProductId(productId);
            existing.setQuantity(existing.getQuantity() - quantity);
            return repo.save(existing);
        }catch (RuntimeException e){
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Inventory not found for productId " + productId
            );
        }
    }
}

