package com.legacylibrary;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Partie 1B · Tests de caractérisation : ils décrivent ce que fait le code aujourd'hui,
 * même quand c'est étrange (marqué « BUG ? »).
 */
class CharacterizationTest {

    private final BookRepository books = new InMemoryBookRepository();
    private final UserRepository users = new InMemoryUserRepository();
    private final TestData testData = new TestData(books, users);
    private final BookService bookService = new BookService(books);
    private final UserService userService = new UserService(users);
    private final LoanService loanService = new LoanService(bookService, userService, List.of());


    @Test
    @DisplayName("createLoan est sensible à la casse du nom d'utilisateur")
    void createLoanIsCaseSensitiveOnTheUserName() {
        // Arrange : l'utilisatrice s'appelle « Alice »

        // Act
        Loan loan = loanService.createLoan("123-456", "alice");

        // Assert
        assertNull(loan);
    }
}
