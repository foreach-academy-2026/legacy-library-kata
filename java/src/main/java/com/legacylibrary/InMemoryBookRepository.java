package com.legacylibrary;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>(List.of(
            BookFactory.paperBook("123-456", "Clean Code", "Robert C. Martin"),
            BookFactory.eBook("999-888", "Effective Java", "Joshua Bloch", "PDF")
    ));

    @Override
    public Optional<Book> findByIsbn(String isbn) {
        return books.stream().filter(book -> book.getIsbn().equals(isbn)).findFirst();
    }

    @Override
    public List<Book> findAll() {
        return Collections.unmodifiableList(books);
    }

    @Override
    public void add(Book book) {
        books.add(book);
    }
}
