package com.legacylibrary;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findByName(String name);
    List<User> findAll();
    void add(User user);
}
