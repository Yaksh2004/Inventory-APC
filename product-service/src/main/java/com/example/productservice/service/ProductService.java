package com.example.productservice.service;

import com.example.productservice.entity.Product;
import com.example.productservice.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;
    public ProductService(ProductRepository repo){ this.repo = repo; }

    public Product findByProductId(Long productId) {
        return repo.findByProductId(productId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Product not found with productId: " + productId
                ));
    }

    public Product save(Product p){
        boolean exists = repo.findByProductId(p.getProductId()).isPresent();
        if (exists) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Product already exists with productId: " + p.getProductId()
            );
        }
        return repo.save(p);
    }

    public Product update(Long id, Product p){
        Product existing = findByProductId(id);
        existing.setName(p.getName());
        existing.setPrice(p.getPrice());
        return repo.save(existing);
    }

    public List<Product> findAll(){
        return repo.findAll();
    }

    public void delete(Long id){
        Product product = findByProductId(id);
        repo.delete(product);
    }
}
