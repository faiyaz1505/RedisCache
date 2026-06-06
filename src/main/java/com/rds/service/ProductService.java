package com.rds.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rds.dto.ProductDto;
import com.rds.entity.Product;
import com.rds.repo.ProductRepo;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepo productRepo;
	
	
	public ProductDto createProduct( ProductDto productDto) {
		Product product=new Product();
		product.setName(productDto.name());
		product.setPrice(productDto.price());
		Product save = productRepo.save(product);
		return new ProductDto(save.getId(), save.getName(), save.getPrice());
	}
	
	public ProductDto getProduct(Long id) {
		Product product=productRepo.findById(id).orElseThrow(()->new IllegalArgumentException("Cannot find id: "+id));
		return new ProductDto(product.getId(), product.getName(), product.getPrice());
	}

	public ProductDto updateProduct(ProductDto productDto) {
		Product product=productRepo.findById(productDto.id()).orElseThrow(()->new IllegalArgumentException("Cannot find id: "+productDto.id()));
		product.setName(productDto.name());
		product.setPrice(productDto.price());
		Product save = productRepo.save(product);
		return new ProductDto(save.getId(), save.getName(), save.getPrice());
	}

	public void deleteProduct(Long id) {
		productRepo.deleteById(id);		
	}
	
	

}
