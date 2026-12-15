package com.legacylibrary;

/**
 * Aide pour préparer les données d'un test (la partie « Arrange »).
 *
 * Au démarrage, la bibliothèque contient :
 *  - les utilisateurs Alice (STUDENT) et Bob (TEACHER) ;
 *  - le livre « Clean Code » (ISBN 123-456) et le livre numérique « Effective Java » (ISBN 999-888).
 */
final class TestData {

    private TestData() {
    }

    /** Ajoute un livre papier disponible à la bibliothèque. */
    static Book addBook(String isbn) {
        Book book = new Book(isbn, "Livre " + isbn, "Auteur inconnu");
        DatabaseHelper.books.add(book);
        return book;
    }

    /** Ajoute un livre numérique à la bibliothèque. */
    static EBook addEBook(String isbn) {
        EBook ebook = new EBook(isbn, "Livre numérique " + isbn, "Auteur inconnu", "EPUB");
        DatabaseHelper.books.add(ebook);
        return ebook;
    }

    /** Ajoute un utilisateur. Types possibles : STUDENT, TEACHER, LIBRARIAN, GUEST. */
    static User addUser(String name, String type) {
        User user = new User(name, type);
        DatabaseHelper.users.add(user);
        return user;
    }
}
