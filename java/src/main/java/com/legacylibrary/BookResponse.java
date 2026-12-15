package com.legacylibrary;

public record BookResponse(String isbn, String title, String author, boolean borrowed, boolean lendable) {

    public static BookResponse from(Book book) {
        return new BookResponse(book.getIsbn(), book.getTitle(), book.getAuthor(), book.isBorrowed(), book.isLendable());
    }
}
