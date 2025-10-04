package com.inventorymanagementsystem1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.inventorymanagementsystem1.model.Seller;
import com.inventorymanagementsystem1.service.SellerService;

@RestController
@RequestMapping("/api/seller")
public class SellerController {

    @Autowired
    private SellerService service;  

   
    @PostMapping
    public Seller addSeller(@RequestBody Seller s) {
        return service.addSeller(s);
    }

   
    @GetMapping
    public List<Seller> getAllSellers() {
        return service.getAllSellers();
    }

    
    @PutMapping("/{id}")
    public Seller updateSeller(@PathVariable Long id, @RequestBody Seller s) {
        return service.updateSeller(id, s);
    }

    
    @DeleteMapping("/{id}")
    public String deleteSeller(@PathVariable Long id) {
        service.deleteSeller(id);
        return "Seller deleted successfully";
    }
}
