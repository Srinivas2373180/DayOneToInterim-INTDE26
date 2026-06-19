package com.cts.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.model.Product;
import com.cts.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;


	@PostMapping
	public ResponseEntity<Product> saveProduct(@RequestBody Product product)
	{
		return ResponseEntity.status(201).body(productService.saveProduct(product));
		
	}
	

	@GetMapping
	public ResponseEntity <List<Product>> getAllProducts()
	{
		return ResponseEntity.ok(productService.getAllProducts());
		
	}
	
    @GetMapping("/{id}")

    public ResponseEntity<Product> getProduct(@PathVariable("id") Integer id) 
   {
        Product product =
                productService.getProduct(id);

        if (product == null) {

            return ResponseEntity.notFound().build();

        }
        return ResponseEntity.ok(product);

    }


    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Integer id,@RequestBody Product product) {

        Product existing =
                productService.getProduct(id);

//        product.setProductId(id);
        return ResponseEntity.ok(productService.saveProduct(product));

    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Integer id) {

        Product existing =
                productService.getProduct(id);

        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

       productService.deleteProduct(id);

        return ResponseEntity.ok("Product Deleted Successfully");

    }

  
    @GetMapping("/{productName}")
    public List<Product> findByProductName(@PathVariable   String productName)
    {
    	
    	return productService.findByProductName(productName);
    }

}
