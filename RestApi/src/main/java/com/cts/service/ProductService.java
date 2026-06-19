package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.exception.ProductNotFoundException;
import com.cts.model.Product;
import com.cts.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	public Product saveProduct(Product product)
	{
		return productRepository.save(product);
	}
	
	public List<Product> getAllProducts()
	{
		return productRepository.findAll();
	}
	public Product getProduct(Integer id)
	{
		return productRepository.findById(id)
				.orElseThrow(() ->
                new ProductNotFoundException(
                        "Product not found with id : " + id
                ));
	}

    public void deleteProduct(Integer id) {

      Product product=   productRepository.findById(id).orElseThrow(() ->
         new ProductNotFoundException(
                 "Product not found with id : " + id
         ));

         productRepository.delete(product);
    }

    public List<Product> findByProductName(String productName)
    {
    	
    	return productRepository.findByProductName(productName);
    }

    public List<Product> searchByName(String name) {
        return productRepository.findByProductName(name);

    }

}
