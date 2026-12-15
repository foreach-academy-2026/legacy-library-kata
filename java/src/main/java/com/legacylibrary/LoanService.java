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

        int loanCount = user.getLoans().size();
        if ("STUDENT".equals(user.getType()) && loanCount >= 3) {
            throw new RuntimeException("Students max 3 loans");
        } else if ("TEACHER".equals(user.getType()) && loanCount >= 5) {
            throw new RuntimeException("Teachers max 5 loans");
        } else if ("LIBRARIAN".equals(user.getType()) && loanCount >= 10) {
            throw new RuntimeException("Librarians max 10 loans");
        } else if ("GUEST".equals(user.getType()) && loanCount >= 1) {
            throw new RuntimeException("Guests max 1 loan");
        }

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
