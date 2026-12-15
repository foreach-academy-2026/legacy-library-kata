package com.legacylibrary;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class LibraryController {
    private final BookService bookService;
    private final UserService userService;
    private final LoanService loanService;

    public LibraryController(BookService bookService, UserService userService, LoanService loanService) {
        this.bookService = bookService;
        this.userService = userService;
        this.loanService = loanService;
    }

    @PostMapping("/loans")
    public LoanResponse createLoan(@RequestBody Map<String, String> request) {
        Loan loan = loanService.createLoan(request.get("isbn"), request.get("userName"));
        return loan == null ? null : LoanResponse.from(loan);
    }

    @GetMapping("/users/{name}/loans")
    public ResponseEntity<List<LoanResponse>> getUserLoans(@PathVariable String name) {
        List<Loan> loans = loanService.listLoansFor(name);
        if (loans == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(loans.stream().map(LoanResponse::from).toList());
    }

    @GetMapping("/books")
    public List<BookResponse> getBooks() {
        return bookService.getAllBooks().stream().map(BookResponse::from).toList();
    }

    @GetMapping("/users")
    public List<UserResponse> getUsers() {
        return userService.getAllUsers().stream().map(UserResponse::from).toList();
    }
}
