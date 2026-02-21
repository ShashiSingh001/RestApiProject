package com.jsp.productapi.service;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jsp.productapi.entity.Product;
import com.jsp.productapi.repository.ProductRepo;

@Service
public class ProductService {
	
	@Autowired
	ProductRepo productRepository;
	
	public Map<String,Object> addProduct(Product product) {
		if(productRepository.existsByName(product.getName()))
			throw new IllegalArgumentException(product.getName()+ "Already Exist");
		productRepository.save(product);
		return Map.of("message","Product Added Success","product", product);
	}

	public Map<String, Object> getProducts(int page,int size,String sortBy, boolean desc) {
		List<Product> products=productRepository.findAll(
				PageRequest.of(page-1, size,desc?Sort.by(sortBy).descending() :Sort.by(sortBy).ascending())).getContent();
		if(products.isEmpty())
			throw new NoSuchElementException("No Products Present");
		return Map.of("message","Product Found","products",products);
	}
	
	public Map<String, Object> getById(Long id) {
		Product product=productRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No roduct with id:"+ id));
		return Map.of("message","Product Found","product",product);
	}
	
	public Map<String, Object> getByName(String name) {
		Product product=productRepository.findByName(name).orElseThrow(()-> new NoSuchElementException("No roduct with id:"+ name));
		return Map.of("message","Product Found","product",product);
	}
	
	public Map<String, Object> getByCategory(String category) {
		List<Product> products=productRepository.findByCategory(category);
		if(products.isEmpty())
			throw new NoSuchElementException("No Products Present");
		return Map.of("message","Product Found","products",products);
	}

	public void deleteById(Long id) {
		productRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No roduct with id:"+ id));
		productRepository.deleteById(id);
	}

	public Map<String, Object> updateCompletly(Long id, Product product) {
		productRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No roduct with id:"+ id));
		product.setId(id);
		productRepository.save(product);
		return Map.of("message","Product Updated Success","products",product);
	}

	public Map<String, Object> partialUpdate(Long id, Product product) {
		Product oldProduct=productRepository.findById(id).orElseThrow(()-> new NoSuchElementException("No roduct with id:"+ id));
		if(product.getCategory()!=null)
			oldProduct.setCategory(product.getCategory());
		if(product.getDescription()!=null)
			oldProduct.setDescription(product.getDescription());
		if(product.getName()!=null)
			oldProduct.setName(product.getName());
		if(product.getPrice()!=null)
			oldProduct.setPrice(product.getPrice());
		if(product.getImageLink()!=null)
			oldProduct.setImageLink(product.getImageLink());
		productRepository.save(oldProduct);		
		return Map.of("message","Product Updated Success","products",oldProduct);
		
	}

	

}
