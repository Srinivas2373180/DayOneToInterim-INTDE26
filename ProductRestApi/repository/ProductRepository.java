package com.cts.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.cts.model.Product;

@Repository
public class ProductRepository {

	private List<Product> productList=new ArrayList<>();
	
	
	public String addProduct(Product product)
	{
		productList.add(product);
		
		return "Product added...";
	}
	
	public String deleteProduct(int id)
	{

		  productList.removeIf(p -> p.getProductId() ==(id));

		return "Product Deleted....";
	}
	
	
	public List<Product> getAllProducts()
	{
		
		return productList;
	}
	
	public Product updateProduct(int id, Product updatedproduct)
	{
		
		for(int i=0;i<productList.size();i++)
		{

			  Product existingProduct=productList.get(i);
			  
			
			  if(existingProduct.getProductId()==id)
			  {
				  existingProduct.setProductName(updatedproduct.getProductName());
				  existingProduct.setPrice(updatedproduct.getPrice());
				  existingProduct.setQty(updatedproduct.getQty());

				  return existingProduct;
			  }
			
		}
		  return null;
			
	}

	public Optional<Product> findById(int id)
	{
		
		return productList.stream()
				.filter(p->p.getProductId()==id).findFirst();
	}
}
