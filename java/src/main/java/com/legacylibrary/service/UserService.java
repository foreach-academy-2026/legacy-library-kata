package com.legacylibrary.service;

import com.legacylibrary.domain.Loan;
import com.legacylibrary.domain.User;
import com.legacylibrary.exception.UserNotFoundException;
import com.legacylibrary.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository users;

    public UserService(UserRepository users) {
        this.users = users;
    }

    public List<User> findAll() {
        return users.findAll();
    }

    public Optional<User> findByName(String name) {
        return users.findByName(name);
    }

    public List<Loan> listLoansFor(String name) {
        return users.findByName(name)
                .map(User::getLoans)
                .orElseThrow(() -> new UserNotFoundException(name));
    }
}
