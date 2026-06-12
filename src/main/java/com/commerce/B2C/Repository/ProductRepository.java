package com.commerce.B2C.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.commerce.B2C.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByStockQuantityGreaterThan(int quantity);
    List<Product> findByCategory(String category);
}
