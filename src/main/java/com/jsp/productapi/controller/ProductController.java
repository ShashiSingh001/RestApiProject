package com.jsp.productapi.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.jsp.productapi.entity.Product;
import com.jsp.productapi.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
public class ProductController {


	@Autowired
	ProductService productService;	
	
	@PostMapping("/products")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary="save a Product", description = "Send a JSON of Product it will save it")
	public Map<String,Object> save(@RequestBody Product product) {
		return productService.addProduct(product);
	}
	
	@GetMapping("/products")
	@ResponseStatus(HttpStatus.OK)
	public Map<String,Object> getProduct(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10")int size,
			@RequestParam(defaultValue = "id")String sortby,@RequestParam(defaultValue = "false") boolean desc) {
		return productService.getProducts(page,size,sortby,desc);
	}
	
	@GetMapping("/products/{id}")
	@ResponseStatus(HttpStatus.OK)
	public Map<String,Object> getById(@PathVariable Long id) {
		return productService.getById(id);
	}
	
	@GetMapping("/products/name/{name}")
	@ResponseStatus(HttpStatus.OK)
	public Map<String,Object> getByName(@PathVariable String name) {
		return productService.getByName(name);
	}
	
	@GetMapping("/products/category/{category}")
	@ResponseStatus(HttpStatus.OK)
	public Map<String,Object> getProductByCategory(@PathVariable String category) {
		return productService.getByCategory(category);
	}
	
	@DeleteMapping("/products/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteById(@PathVariable Long id) {
		productService.deleteById(id);
	}
	
	@PutMapping("/products/{id}")
	@ResponseStatus(HttpStatus.OK)
	public Map<String,Object> updateProductCompletly(@PathVariable Long id,@RequestBody Product product) {
		return productService.updateCompletly(id,product);
	}
	
	@PatchMapping("/products/{id}")
	@ResponseStatus(HttpStatus.OK)
	public Map<String,Object> updateProductPartially(@PathVariable Long id,@RequestBody Product product) {
		return productService.partialUpdate(id,product);
	}
	
}
