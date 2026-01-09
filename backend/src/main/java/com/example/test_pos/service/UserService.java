package com.example.test_pos.service;

import com.example.test_pos.entity.User;
import com.example.test_pos.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public User createUser(User user) {
        return repo.save(user);
    }

    // READ ALL
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // READ BY USER CODE
    public User getUserByCode(String code) {
        return repo.findByUserCode(code)
                .orElseThrow(() -> new RuntimeException("User not found: " + code));
    }

    // UPDATE BY USER CODE
    public User updateUser(String code, User updated) {
        User existing = getUserByCode(code);
        existing.setUserName(updated.getUserName());
        existing.setUserEmail(updated.getUserEmail());
        existing.setUserPassword(updated.getUserPassword());
        return repo.save(existing);
    }

    // DELETE BY USER CODE
    public void deleteUser(String code) {
        repo.deleteByUserCode(code);
    }
}
