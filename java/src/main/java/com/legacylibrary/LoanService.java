package com.legacylibrary;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {
    private final BookService bookService;
    private final UserService userService;

    public LoanService(BookService bookService, UserService userService) {
        this.bookService = bookService;
        this.userService = userService;
    }

    public Loan createLoan(String isbn, String userName) {
        User user = userService.findUser(userName);
        Book book = bookService.findBook(isbn);
        if (book == null || user == null || book.isBorrowed()) {
            return null;
        }

        if (!book.isLendable()) {
            throw new RuntimeException("Cannot borrow EBooks!");
        }
        LoanPolicies.forUserType(user.getType()).checkCanBorrow(user);

        book.markAsBorrowed();
        Loan loan = new Loan(book, user);
        user.addLoan(loan);
        System.out.println("Notify: book " + book.getTitle() + " was borrowed by " + user.getName());
        return loan;
    }

    public List<Loan> listLoansFor(String userName) {
        User user = userService.findUser(userName);
        return user == null ? null : user.getLoans();
    }
}
