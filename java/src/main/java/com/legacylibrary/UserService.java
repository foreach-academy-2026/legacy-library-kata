package com.legacylibrary;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User findUser(String name) {
        return userRepository.findByName(name).orElse(null);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
