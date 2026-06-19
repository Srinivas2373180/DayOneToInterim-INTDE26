package com.cts.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cts.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // JAVA 17 FEATURE: Text Blocks for cleaner multi-line queries
    @Query("""
           SELECT p FROM Product p 
           WHERE p.category = :category 
           ORDER BY p.price DESC
           """)
    List<Product> findByCategoryOrderByPriceDesc(@Param("category") String category);
}