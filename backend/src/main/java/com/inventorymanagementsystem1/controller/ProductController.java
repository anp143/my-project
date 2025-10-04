package com.inventorymanagementsystem1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.inventorymanagementsystem1.model.Product;
import com.inventorymanagementsystem1.service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    private ProductService pservice;

    // ✅ POST: Add a product
    @PostMapping
    public Product addProduct(@RequestBody Product p) {
        return pservice.addProduct(p);
    }

    // ✅ GET: Get all products
    @GetMapping
    public List<Product> getAll() {
        return pservice.getAllProducts();
    }

    // ✅ GET: Get products by category
    @GetMapping("/category/{categoryId}")
    public List<Product> getCategoryBy(@PathVariable Long categoryId) {
        return pservice.getProductByCategory(categoryId);
    }

    // ✅ DELETE: Delete product by ID
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        pservice.deleteProduct(id);
        return "Product deleted";
    }

    // ✅ PUT: Update full product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product p) {
        return pservice.updateProduct(id, p);
    }

    // ✅ PUT: Update only stock (quantity)
    @PutMapping("/stock/{id}")
    public Product updateStock(@PathVariable Long id, @RequestParam int quantity) {
        return pservice.updateStock(id, quantity);
    }
}
