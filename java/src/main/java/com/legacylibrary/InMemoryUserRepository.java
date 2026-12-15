package com.legacylibrary;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private final List<User> users = new ArrayList<>(List.of(
            new User("Alice", "STUDENT"),
            new User("Bob", "TEACHER")
    ));

    @Override
    public Optional<User> findByName(String name) {
        return users.stream().filter(user -> user.getName().equals(name)).findFirst();
    }

    @Override
    public List<User> findAll() {
        return Collections.unmodifiableList(users);
    }

    @Override
    public void add(User user) {
        users.add(user);
    }
}
