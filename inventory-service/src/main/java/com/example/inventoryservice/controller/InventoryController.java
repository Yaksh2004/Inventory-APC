package com.example.inventoryservice.controller;

import com.example.inventoryservice.entity.Inventory;
import com.example.inventoryservice.service.InventoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryService svc;
    public InventoryController(InventoryService svc) {
        this.svc = svc;
    }

    @PostMapping
    public Inventory createOrUpdate(@RequestBody Inventory i) {
        return svc.save(i);
    }

    @GetMapping
    public List<Inventory> all() {
        return svc.findAll();
    }

    @GetMapping("/{productId}")
    public Inventory byProduct(@PathVariable Long productId) {
        return svc.findByProductId(productId);
    }

    @PutMapping("/{productId}")
    public Inventory update(@PathVariable Long productId, @RequestBody Inventory i) {
        return svc.update(productId, i);
    }

    @PutMapping("/{productId}/reduce")
    public Inventory reduceStock(@PathVariable Long productId, @RequestParam Integer quantity) {
        return svc.reduceStock(productId, quantity);
    }


    @DeleteMapping("/{productId}")
    public void delete(@PathVariable Long productId) {
        svc.deleteByProductId(productId);
    }
}

