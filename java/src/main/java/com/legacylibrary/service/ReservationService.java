package com.legacylibrary.service;

import com.legacylibrary.domain.Book;
import com.legacylibrary.domain.PaperBook;
import com.legacylibrary.domain.User;
import com.legacylibrary.repository.BookRepository;
import com.legacylibrary.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReservationService {
    private final BookRepository books;
    private final UserRepository users;

    public ReservationService(BookRepository books, UserRepository users) {
        this.books = books;
        this.users = users;
    }

    /** Un livre se réserve seulement s'il est emprunté, et par quelqu'un d'autre. */
    public boolean reserve(String isbn, String userName) {
        Optional<Book> book = books.findByIsbn(isbn);
        Optional<User> user = users.findByName(userName);
        if (book.isEmpty() || user.isEmpty()) {
            return false;
        }
        return book.get() instanceof PaperBook paperBook
                && paperBook.isBorrowed()
                && !user.get().hasBorrowed(paperBook);
    }
}
