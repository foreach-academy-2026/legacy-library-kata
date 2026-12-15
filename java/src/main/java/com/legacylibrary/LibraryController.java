package com.legacylibrary;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class LibraryController {
    private LibraryManager manager = new LibraryManager();

    @PostMapping("/loans")
    public Loan createLoan(@RequestBody Map<String, String> request) {
        return manager.createLoan(
                request.get("isbn"),
                request.get("userName")
        );
    }

    @GetMapping("/users/{name}/loans")
    public ResponseEntity<List<Loan>> getUserLoans(@PathVariable String name) {
        // Exposes internal structure and uses static state directly
        User user = LibraryManager.users.stream()
                .filter(u -> u.getName() != null && u.getName().equals(name))
                .findFirst()
                .orElse(null);
        return user != null ? ResponseEntity.ok(user.getLoans()) : ResponseEntity.notFound().build();
    }

    @GetMapping("/books")
    public List<Book> getBooks() { return LibraryManager.books; }

    @GetMapping("/users")
    public List<User> getUsers() { return LibraryManager.users; }
}
