package com.jsp.productapi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.productapi.entity.Product;

public interface ProductRepo extends JpaRepository<Product, Long>{
	boolean existsByName(String name);
	
	Optional<Product> findByName(String name);
	
	List<Product> findByCategory(String category);
}
