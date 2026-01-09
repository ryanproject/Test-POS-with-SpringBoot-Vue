package com.example.test_pos.controller;

import com.example.test_pos.entity.User;
import com.example.test_pos.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public User createUser(@RequestBody User user) {
        return service.createUser(user);
    }

    // READ ALL
    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    // READ BY USER CODE
    @GetMapping("/{code}")
    public User getUserByCode(@PathVariable String code) {
        return service.getUserByCode(code);
    }

    // UPDATE BY USER CODE
    @PutMapping("/{code}")
    public User updateUser(@PathVariable String code, @RequestBody User user) {
        return service.updateUser(code, user);
    }

    // DELETE BY USER CODE
    @DeleteMapping("/{code}")
    public void deleteUser(@PathVariable String code) {
        service.deleteUser(code);
    }
}
