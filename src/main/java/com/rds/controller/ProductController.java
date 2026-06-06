package com.rds.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.rds.dto.ProductDto;
import com.rds.service.ProductService;

import jakarta.persistence.PersistenceUnits;

@RestController
@RequestMapping("/api/product")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	
	@PostMapping
	@ResponseStatus(value = HttpStatus.CREATED)
	public ProductDto createProduct(@RequestBody ProductDto productDto) {
		return productService.createProduct(productDto);
	}
	
	@GetMapping("/{id}")
	public ProductDto getProduct(@PathVariable Long id) {
		return productService.getProduct(id);
	}
	
	@PutMapping
	public ProductDto updateProduct(@RequestBody ProductDto productDto) {
		return productService.updateProduct(productDto);
	}
	
	@DeleteMapping("/{id}")
	public void deleteProduct(@PathVariable Long id) {
		productService.deleteProduct(id);
	}

}
