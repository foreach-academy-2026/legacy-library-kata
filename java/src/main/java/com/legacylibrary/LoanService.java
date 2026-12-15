package com.legacylibrary;

import java.util.List;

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

        LoanPolicies.forUserType(user.getType()).checkCanBorrow(user);

        book.borrow(user);
        Loan loan = user.getLoans().get(user.getLoans().size() - 1);
        DatabaseHelper.loans.add(loan);
        System.out.println("Notify: book " + book.getTitle() + " was borrowed by " + user.getName());
        return loan;
    }

    public List<Loan> listLoansFor(String userName) {
        User user = userService.findUser(userName);
        return user == null ? null : user.getLoans();
    }
}
