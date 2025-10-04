package com.inventorymanagementsystem1.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.inventorymanagementsystem1.model.User;
import com.inventorymanagementsystem1.service.UserService;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ✅ POST: Register a new user with JSON body
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        return userService.register(user);
    }

    // ✅ POST: Login with JSON body (recommended)
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userService.login(user.getEmail(), user.getPassword());
    }

    // ✅ GET: Login using query parameters (optional for testing)
    @GetMapping("/login")
    public String loginGet(@RequestParam String email, @RequestParam String password) {
        return userService.login(email, password);
    }

    // ✅ GET: Get all registered users
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
}
