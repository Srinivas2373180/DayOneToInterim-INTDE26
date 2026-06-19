package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cts.model.Product;
import com.cts.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@GetMapping("/products")
	public List<Product> getProductList()
	{
		 return productService.getProducts();
		 
		 
	}
	
	@PostMapping("/addProduct")
	public String addProduct(@RequestBody Product product)
	{
		productService.addProduct(product);
		
		return "Product Added...";
	}
	
	
	@DeleteMapping("/delete/{id}")
	public String deleteProduct(@PathVariable int id)
	{
	       productService.deleteProduct(id);
	       return "Product Deleted...";
	}
	
	@PutMapping("product/{id}")
	public String productUpdates(@PathVariable("id") int id,@RequestBody Product product)
	{
		productService.updateProduct(id, product);
		
		return "Product Updated....";
	}
}	
