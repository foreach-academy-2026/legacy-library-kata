package com.legacylibrary;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class LibraryController {
    private final BookService bookService = new BookService();
    private final UserService userService = new UserService();
    private final LoanService loanService = new LoanService(bookService, userService);

    @PostMapping("/loans")
    public Loan createLoan(@RequestBody Map<String, String> request) {
        return loanService.createLoan(request.get("isbn"), request.get("userName"));
    }

    @GetMapping("/users/{name}/loans")
    public ResponseEntity<List<Loan>> getUserLoans(@PathVariable String name) {
        List<Loan> loans = loanService.listLoansFor(name);
        return loans != null ? ResponseEntity.ok(loans) : ResponseEntity.notFound().build();
    }

    @GetMapping("/books")
    public List<Book> getBooks() { return bookService.getAllBooks(); }

    @GetMapping("/users")
    public List<User> getUsers() { return userService.getAllUsers(); }
}
