package com.legacylibrary;

import java.util.List;

public class BookService {

    public Book findBook(String isbn) {
        return DatabaseHelper.books.stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .findFirst()
                .orElse(null);
    }

    public List<Book> getAllBooks() {
        return DatabaseHelper.books;
    }
}
