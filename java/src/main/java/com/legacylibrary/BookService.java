package com.legacylibrary;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book findBook(String isbn) {
        return bookRepository.findByIsbn(isbn).orElse(null);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
}
