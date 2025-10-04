package com.inventorymanagementsystem1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inventorymanagementsystem1.model.Category;
import com.inventorymanagementsystem1.model.Product;
import com.inventorymanagementsystem1.repo.categoryRepository;
import com.inventorymanagementsystem1.repo.ProductRepository;


@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    @Autowired
    private categoryRepository categoryRepo;

    // ✅ Add Product
    public Product addProduct(Product p) {
        Long categoryId = p.getCategory().getId();
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        p.setCategory(category); // Ensures full Category is set
        return repo.save(p);
    }

    // ✅ Get All Products
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // ✅ Get Products by Category ID
    public List<Product> getProductByCategory(Long categoryId) {
        return repo.findByCategoryId(categoryId);
    }

    // ✅ Delete Product by ID
    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }

    // ✅ Update Product
    public Product updateProduct(Long id, Product newProductData) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Set fields
        existing.setName(newProductData.getName());
        existing.setPrice(newProductData.getPrice());
        existing.setQuantity(newProductData.getQuantity());

        // Set full Category
        Long categoryId = newProductData.getCategory().getId();
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        existing.setCategory(category);

        return repo.save(existing);
    }

    // ✅ Update only Stock (quantity)
    public Product updateStock(Long id, int newQuantity) {
        Product existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        existing.setQuantity(newQuantity);
        return repo.save(existing);
    }
}
