package com.mayur.CrudApp.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.mayur.CrudApp.Entity.Products;

@Repository
public interface ProductRepository extends JpaRepository<Products, Integer> {
	
}