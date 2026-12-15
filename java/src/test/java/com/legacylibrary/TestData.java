package com.legacylibrary;

/**
 * Aide pour préparer les données d'un test (la partie « Arrange »).
 *
 * Au démarrage, la bibliothèque contient :
 *  - les utilisateurs Alice (STUDENT) et Bob (TEACHER) ;
 *  - le livre « Clean Code » (ISBN 123-456) et le livre numérique « Effective Java » (ISBN 999-888).
 */
final class TestData {
    private final BookRepository books;
    private final UserRepository users;

    TestData(BookRepository books, UserRepository users) {
        this.books = books;
        this.users = users;
    }

    /** Ajoute un livre papier disponible à la bibliothèque. */
    Book addBook(String isbn) {
        Book book = BookFactory.paperBook(isbn, "Livre " + isbn, "Auteur inconnu");
        books.add(book);
        return book;
    }

    /** Ajoute un livre numérique à la bibliothèque. */
    Book addEBook(String isbn) {
        Book ebook = BookFactory.eBook(isbn, "Livre numérique " + isbn, "Auteur inconnu", "EPUB");
        books.add(ebook);
        return ebook;
    }

    /** Ajoute un utilisateur. Types possibles : STUDENT, TEACHER, LIBRARIAN, GUEST. */
    User addUser(String name, String type) {
        User user = new User(name, type);
        users.add(user);
        return user;
    }
}
