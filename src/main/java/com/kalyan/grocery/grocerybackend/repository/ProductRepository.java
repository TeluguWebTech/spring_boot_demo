package com.kalyan.grocery.grocerybackend.repository;

import com.kalyan.grocery.grocerybackend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}