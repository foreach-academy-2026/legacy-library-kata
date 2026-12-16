package com.legacylibrary;

import com.legacylibrary.domain.BookFormat;
import com.legacylibrary.domain.EBook;
import com.legacylibrary.domain.PaperBook;
import com.legacylibrary.domain.User;
import com.legacylibrary.domain.UserType;
import com.legacylibrary.repository.InMemoryBookRepository;
import com.legacylibrary.repository.InMemoryLoanRepository;
import com.legacylibrary.repository.InMemoryUserRepository;
import com.legacylibrary.repository.SampleData;
import com.legacylibrary.service.BookService;
import com.legacylibrary.service.LoanService;
import com.legacylibrary.service.ReservationService;
import com.legacylibrary.service.UserService;

import java.util.List;

/** Une bibliothèque neuve par test : Alice, Bob, « Clean Code » (123-456) et l'e-book 999-888. */
final class TestLibrary {
    final InMemoryBookRepository books = new InMemoryBookRepository();
    final InMemoryUserRepository users = new InMemoryUserRepository();
    final InMemoryLoanRepository loans = new InMemoryLoanRepository();

    final BookService bookService = new BookService(books);
    final UserService userService = new UserService(users);
    final LoanService loanService = new LoanService(books, users, loans, List.of());
    final ReservationService reservationService = new ReservationService(books, users);

    TestLibrary() {
        new SampleData(books, users, loans);
    }

    PaperBook addBook(String isbn) {
        PaperBook book = new PaperBook("Livre " + isbn, "Auteur inconnu", isbn);
        books.save(book);
        return book;
    }

    EBook addEBook(String isbn) {
        EBook ebook = new EBook("Livre numérique " + isbn, "Auteur inconnu", isbn, BookFormat.EPUB);
        books.save(ebook);
        return ebook;
    }

    User addUser(String name, UserType type) {
        User user = new User(name, type);
        users.save(user);
        return user;
    }

    User user(String name) {
        return users.findByName(name).orElseThrow();
    }

    boolean isBorrowed(String isbn) {
        return books.findByIsbn(isbn).map(book -> book instanceof PaperBook p && p.isBorrowed()).orElse(false);
    }
}
