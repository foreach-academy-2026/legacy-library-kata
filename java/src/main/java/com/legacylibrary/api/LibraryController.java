package com.legacylibrary.api;

import com.legacylibrary.service.BookService;
import com.legacylibrary.service.LoanService;
import com.legacylibrary.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LibraryController {
    private final LoanService loanService;
    private final BookService bookService;
    private final UserService userService;

    public LibraryController(LoanService loanService, BookService bookService, UserService userService) {
        this.loanService = loanService;
        this.bookService = bookService;
        this.userService = userService;
    }

    @PostMapping("/loans")
    public LoanDto createLoan(@RequestBody LoanRequest request) {
        return LoanDto.from(loanService.createLoan(request.isbn(), request.userName()));
    }

    @GetMapping("/users/{name}/loans")
    public List<LoanDto> getUserLoans(@PathVariable String name) {
        return userService.listLoansFor(name).stream().map(LoanDto::from).toList();
    }

    @GetMapping("/books")
    public List<BookDto> getBooks() {
        return bookService.findAll().stream().map(BookDto::from).toList();
    }

    @GetMapping("/users")
    public List<UserDto> getUsers() {
        return userService.findAll().stream().map(UserDto::from).toList();
    }
}
