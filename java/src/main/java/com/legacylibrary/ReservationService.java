package com.legacylibrary;

import org.springframework.stereotype.Service;

@Service
public class ReservationService {
    private final BookService bookService;
    private final UserService userService;

    public ReservationService(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
    }

    public boolean reserve(String isbn, String userName) {
        User user = userService.findUser(userName);
        Book book = bookService.findBook(isbn);
        if (book == null || user == null) {
            return false;
        }
        boolean borrowedByThisUser = user.getLoans().stream().anyMatch(loan -> loan.getBook() == book);
        return book.isBorrowed() && !borrowedByThisUser;
    }
}
