package com.mayur.CrudApp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mayur.CrudApp.Entity.Products;
import com.mayur.CrudApp.Service.ProductService;

@RestController
@RequestMapping("/products")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	public ProductController() {
		// TODO Auto-generated constructor stub
	}
	
	@PostMapping
	public Products saveProduct(@RequestBody Products product){
		return productService.saveProduct(product);
	}
	
	@GetMapping
	public List<Products> getAllProducts(){
		return productService.getAllProducts();
	}
	
	@GetMapping("/{pId}")
	public Products getProductById(@PathVariable Integer pId) {
		return productService.getProductById(pId);
	}
	
	@PutMapping("/{pId}")
	public Products updateProduct(@PathVariable Integer pId, @RequestBody Products product) { 
        return productService.updateProduct(pId, product);
	}
	
	@DeleteMapping("/{pId}")
	public String deleteProduct(@PathVariable Integer pId) {
	    return productService.deleteProduct(pId);
	}

}
