package com.legacylibrary.repository;

import com.legacylibrary.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    List<User> findAll();

    Optional<User> findByName(String name);

    void save(User user);
}
