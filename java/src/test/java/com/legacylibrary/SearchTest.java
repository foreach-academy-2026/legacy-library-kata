package com.legacylibrary;

import com.legacylibrary.domain.Book;
import com.legacylibrary.domain.User;
import com.legacylibrary.domain.UserType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SearchTest {

    private final TestLibrary library = new TestLibrary();

    @Test
    @DisplayName("trouve un livre grâce à son ISBN")
    void findsABookByIsbn() {
        Book book = library.bookService.findByIsbn("123-456").orElseThrow();

        assertEquals("Clean Code", book.getTitle());
    }

    @Test
    @DisplayName("ne trouve aucun livre pour un ISBN inconnu")
    void findsNoBookForAnUnknownIsbn() {
        assertTrue(library.bookService.findByIsbn("000-000").isEmpty());
    }

    @Test
    @DisplayName("trouve un utilisateur grâce à son nom")
    void findsAUserByName() {
        User user = library.userService.findByName("Alice").orElseThrow();

        assertEquals("Alice", user.getName());
        assertEquals(UserType.STUDENT, user.getType());
    }

    @Test
    @DisplayName("ne trouve aucun utilisateur pour un nom inconnu")
    void findsNoUserForAnUnknownName() {
        assertTrue(library.userService.findByName("Zorro").isEmpty());
    }

    @Test
    @DisplayName("trouve un livre ajouté par le test")
    void findsABookAddedByTheTest() {
        Book added = library.addBook("111");

        assertSame(added, library.bookService.findByIsbn("111").orElseThrow());
    }
}
