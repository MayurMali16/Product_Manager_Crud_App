package com.mayur.CrudApp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mayur.CrudApp.Entity.Products;
import com.mayur.CrudApp.Repository.ProductRepository;

@Service
public class ProductService {

	@Autowired
	private ProductRepository productRepo;
	
	public ProductService() {
		// TODO Auto-generated constructor stub
	}

	public Products saveProduct(Products product) {
		return productRepo.save(product);
	}
	
	public List<Products> getAllProducts() {
		return productRepo.findAll();
	}
	
	public Products getProductById(Integer pId) {
		return productRepo.findById(pId)
				.orElseThrow(() -> new RuntimeException("Product not Found"));
		
	}
	

	public Products updateProduct(Integer pId, Products product) {

	    Products existingProduct = productRepo.findById(pId)
	            .orElseThrow(() -> new RuntimeException("Product not Found"));

	    existingProduct.setPName(product.getPName());
	    existingProduct.setPDescription(product.getPDescription());
	    existingProduct.setPPrice(product.getPPrice());
	    existingProduct.setPQuantity(product.getPQuantity());

	    return productRepo.save(existingProduct);
	}
	
	public String deleteProduct(Integer pId) {
		Products existingProduct = productRepo.findById(pId)
				.orElseThrow(() -> new RuntimeException("Product not Found"));
		
		productRepo.delete(existingProduct);
		
		return "Product deleted sucessfully";
	}
	
	
	
}
