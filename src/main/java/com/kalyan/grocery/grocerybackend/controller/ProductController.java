package com.kalyan.grocery.grocerybackend.controller;

import com.kalyan.grocery.grocerybackend.model.Product;
import com.kalyan.grocery.grocerybackend.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // Create product
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.save(product);
    }

    // Get all products
    @GetMapping
    public List<Product> getAll() {
        return service.getAll();
    }

    // Get product by id
    @GetMapping("/{id}")
    public Product getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Product deleted successfully";
    }
}