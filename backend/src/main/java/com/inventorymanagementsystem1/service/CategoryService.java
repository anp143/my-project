package com.inventorymanagementsystem1.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventorymanagementsystem1.ResourceNotFoundException;
import com.inventorymanagementsystem1.model.Category;
import com.inventorymanagementsystem1.repo.categoryRepository;

@Service
public class CategoryService {
    @Autowired
    private categoryRepository repo;
    public Category createCategory(Category category) {
        return repo.save(category);
    }
    public List<Category> getAllCategories() {
        return repo.findAll();
    }
    public Category getCategoryById(Long id) {
        return repo.findById(id).orElseThrow(() -> new 
        ResourceNotFoundException("Category not found with ID: " + id));
    }
    public Category updateCategory(Long id, Category updatedCategory) {
        Category existing = repo.findById(id).orElseThrow(() -> new
        ResourceNotFoundException("Category not found with ID: " + id));
        existing.setName(updatedCategory.getName());
       return repo.save(existing);
   }
    
    public void deleteCategory(Long id) {
        Category category = repo.findById(id).orElseThrow(() -> new 
        ResourceNotFoundException("Category not found with ID: " + id));
        repo.delete(category);
    }
} 