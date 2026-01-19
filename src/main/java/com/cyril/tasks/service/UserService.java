package com.cyril.tasks.service;

import com.cyril.tasks.repository.User;
import com.cyril.tasks.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(String password) {
        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password darf nicht leer sein");
        }
        if (userRepository.findByPassword(password).isPresent()) {
            User user = userRepository.findByPassword(password).get();
            return user;
        }
        User user = new User(password);
        return userRepository.save(user);
    }

    public User getUserById(Integer userId) {
        return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User nicht gefunden: " + userId));
    }
}