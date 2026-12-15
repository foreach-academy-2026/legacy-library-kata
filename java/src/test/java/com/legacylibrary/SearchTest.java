package com.legacylibrary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Étape 2 · Rechercher un livre ou un utilisateur.
 */
class SearchTest {

    private final BookService bookService = new BookService();
    private final UserService userService = new UserService();
    private final LoanService loanService = new LoanService(bookService, userService);

    @BeforeEach
    void resetDatabase() {
        // La « base de données » est partagée par tous les tests (listes statiques) :
        // on la remet dans son état de départ avant chaque test.
        DatabaseHelper.reset();
    }

    @Test
    @DisplayName("trouve un livre grâce à son ISBN")
    void findsABookByIsbn() {
        // Arrange : au démarrage, « Clean Code » (ISBN 123-456) est dans la bibliothèque

        // Act
        Book book = bookService.findBook("123-456");

        // Assert
        assertNotNull(book);
        assertEquals("Clean Code", book.getTitle());
    }

    @Test
    @DisplayName("ne trouve aucun livre pour un ISBN inconnu")
    void findsNoBookForAnUnknownIsbn() {
        // Arrange : aucun livre n'a l'ISBN 000-000

        // Act
        Book book = bookService.findBook("000-000");

        // Assert
        assertNull(book);
    }

    @Test
    @DisplayName("trouve un utilisateur grâce à son nom")
    void findsAUserByName() {
        // Arrange : au démarrage, Alice est dans la bibliothèque

        // Act
        User user = userService.findUser("Alice");

        // Assert
        assertNotNull(user);
        assertEquals("STUDENT", user.getType());
    }

    @Test
    @DisplayName("ne trouve aucun utilisateur pour un nom inconnu")
    void findsNoUserForAnUnknownName() {
        // Arrange : personne ne s'appelle Zoé

        // Act
        User user = userService.findUser("Zoé");

        // Assert
        assertNull(user);
    }

    @Test
    @DisplayName("trouve un livre ajouté par le test")
    void findsABookAddedByTheTest() {
        // Arrange
        TestData.addBook("111");

        // Act
        Book book = bookService.findBook("111");

        // Assert
        assertNotNull(book);
        assertEquals("111", book.getIsbn());
    }
}
