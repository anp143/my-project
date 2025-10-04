package com.inventorymanagementsystem1.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystem1.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findByCategoryId(Long categoryID);

}
