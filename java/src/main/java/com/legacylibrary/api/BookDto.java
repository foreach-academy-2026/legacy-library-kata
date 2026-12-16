package com.legacylibrary.api;

import com.legacylibrary.domain.Book;
import com.legacylibrary.domain.BookFormat;
import com.legacylibrary.domain.PaperBook;

public record BookDto(String isbn, String title, String author, BookFormat format, boolean borrowed) {

    static BookDto from(Book book) {
        boolean borrowed = book instanceof PaperBook paperBook && paperBook.isBorrowed();
        return new BookDto(book.getIsbn(), book.getTitle(), book.getAuthor(), book.getFormat(), borrowed);
    }
}
