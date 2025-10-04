package com.inventorymanagementsystem1.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.inventorymanagementsystem1.model.Category;

public interface categoryRepository extends JpaRepository<Category,Long>{

}
