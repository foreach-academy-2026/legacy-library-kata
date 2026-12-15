package com.legacylibrary;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {
    private final BookService bookService;
    private final UserService userService;
    private final List<LoanListener> loanListeners;

    public LoanService(BookService bookService, UserService userService, List<LoanListener> loanListeners) {
        this.bookService = bookService;
        this.userService = userService;
        this.loanListeners = loanListeners;
    }

    public Loan createLoan(String isbn, String userName) {
        User user = userService.findUser(userName);
        Book book = bookService.findBook(isbn);
        if (book == null || user == null || book.isBorrowed()) {
            return null;
        }

        if (!book.isLendable()) {
            throw new LoanRefusedException("E-books cannot be borrowed");
        }
        LoanPolicies.forUserType(user.getType()).checkCanBorrow(user);

        book.markAsBorrowed();
        Loan loan = new Loan(book, user);
        user.addLoan(loan);
        loanListeners.forEach(listener -> listener.onLoanCreated(loan));
        return loan;
    }

    public List<Loan> listLoansFor(String userName) {
        User user = userService.findUser(userName);
        return user == null ? null : user.getLoans();
    }
}
