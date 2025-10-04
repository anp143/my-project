package com.inventorymanagementsystem1.service;

import com.inventorymanagementsystem1.model.Category;
import com.inventorymanagementsystem1.model.User;
import com.inventorymanagementsystem1.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }
    public String register(User user) {
        Optional<User> existing = userRepo.findByEmail(user.getEmail());
        if (existing.isPresent()) {
        	
            return "User already exists!";
        }
        userRepo.save(user);
        return "User registered successfully.";
    }
    
    

    public String login(String email, String password) {
        Optional<User> user = userRepo.findByEmailAndPassword(email, password);
        return user.isPresent() ? "Login successful!" : "Invalid email or password.";
    }
}
