package com.cts.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.cts.dto.ProductDto;
import com.cts.entity.Product;
import com.cts.exception.ProductNotFoundException;
import com.cts.repository.ProductRepository;

@Service
public class ProductServiceImpl {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    public Product createProduct(ProductDto dto) {
        Product product = new Product(dto.name(), dto.price(), dto.category());
        return repository.save(product);
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Example showcasing Java 21 Sequenced Collections
    public Product getMostExpensiveProductInCategory(String category) {
        List<Product> products = repository.findByCategoryOrderByPriceDesc(category);
        if (products.isEmpty()) {
            throw new IllegalArgumentException("No products found in category: " + category);
        }
        // JAVA 21 FEATURE: Sequenced Collections (getFirst)
        return products.getFirst(); 
    }

    public Product updateProduct(Long id, ProductDto dto) {
        Product existing = getProductById(id);
        existing.setName(dto.name());
        existing.setPrice(dto.price());
        existing.setCategory(dto.category());
        return repository.save(existing);
    }

    public void deleteProduct(Long id) {
        if (!repository.existsById(id)) {
            throw new ProductNotFoundException(id);
        }
        repository.deleteById(id);
    }
}

