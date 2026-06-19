package com.cts.service;

import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.model.Product;
import com.cts.repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepository;
	
	
	public String addProduct(Product product)
	{
		productRepository.addProduct(product);
		
		return "Added....";
	}
	
	public List<Product> getProducts()
	{
		return productRepository.getAllProducts();
	}
	
	public String deleteProduct(int id)
	{
		return productRepository.deleteProduct(id);
	}
	
	public Product updateProduct(int id, Product product)
	{
	Product p=	productRepository.updateProduct(id, product);
		
		if(p== null)
			throw new RuntimeException("Product not Found with Id "+id);
	
		return p;
	}
}
