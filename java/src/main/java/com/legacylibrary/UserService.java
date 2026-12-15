package com.legacylibrary;

import java.util.List;

public class UserService {

    public User findUser(String name) {
        return DatabaseHelper.users.stream()
                .filter(user -> user.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public List<User> getAllUsers() {
        return DatabaseHelper.users;
    }
}
