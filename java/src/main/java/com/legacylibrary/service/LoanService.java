package com.legacylibrary.service;

import com.legacylibrary.domain.Book;
import com.legacylibrary.domain.Loan;
import com.legacylibrary.domain.PaperBook;
import com.legacylibrary.domain.User;
import com.legacylibrary.exception.BookAlreadyBorrowedException;
import com.legacylibrary.exception.BookNotBorrowableException;
import com.legacylibrary.exception.BookNotFoundException;
import com.legacylibrary.exception.LoanLimitExceededException;
import com.legacylibrary.exception.UserNotFoundException;
import com.legacylibrary.repository.BookRepository;
import com.legacylibrary.repository.LoanRepository;
import com.legacylibrary.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoanService {
    private final BookRepository books;
    private final UserRepository users;
    private final LoanRepository loans;
    private final List<LoanListener> listeners;

    public LoanService(BookRepository books, UserRepository users, LoanRepository loans, List<LoanListener> listeners) {
        this.books = books;
        this.users = users;
        this.loans = loans;
        this.listeners = listeners;
    }

    public Loan createLoan(String isbn, String userName) {
        Book book = books.findByIsbn(isbn).orElseThrow(() -> new BookNotFoundException(isbn));
        User user = users.findByName(userName).orElseThrow(() -> new UserNotFoundException(userName));

        if (!(book instanceof PaperBook paperBook)) {
            throw new BookNotBorrowableException(isbn);
        }
        if (paperBook.isBorrowed()) {
            throw new BookAlreadyBorrowedException(isbn);
        }
        if (!user.canBorrowAnotherBook()) {
            throw new LoanLimitExceededException(userName, user.getType().getLoanPolicy().maxLoans());
        }

        Loan loan = paperBook.borrow(user);
        loans.save(loan);
        listeners.forEach(listener -> listener.onBookBorrowed(loan));
        return loan;
    }
}
