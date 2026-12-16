package com.legacylibrary.service;

import com.legacylibrary.domain.Book;
import com.legacylibrary.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository books;

    public BookService(BookRepository books) {
        this.books = books;
    }

    public List<Book> findAll() {
        return books.findAll();
    }

    public Optional<Book> findByIsbn(String isbn) {
        return books.findByIsbn(isbn);
    }
}
