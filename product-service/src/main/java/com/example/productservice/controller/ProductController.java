package com.example.productservice.controller;

import com.example.productservice.entity.Product;
import com.example.productservice.service.ProductService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService svc;
    public ProductController(ProductService svc)
        {
            this.svc = svc;
        }

    @PostMapping
    public Product create(@RequestBody Product p)
    {
        return svc.save(p);
    }

    @GetMapping
    public List<Product> all(){ return svc.findAll(); }

    @GetMapping("/{id}")
    public Product get(@PathVariable Long id){
        return svc.findByProductId(id);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product p){
        return svc.update(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id)
    {
        svc.delete(id);
    }
}
