package com.legacylibrary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Partie 1B · Tests de caractérisation : ils décrivent ce que fait le code aujourd'hui,
 * même quand c'est étrange (marqué « BUG ? »).
 */
class CharacterizationTest {

    private final BookService bookService = new BookService();
    private final UserService userService = new UserService();
    private final LoanService loanService = new LoanService(bookService, userService);

    @BeforeEach
    void resetDatabase() {
        DatabaseHelper.reset();
    }

    @Test
    @DisplayName("BUG ? Book.borrow refuse le 4e emprunt d'un étudiant mais l'enregistre quand même")
    void bookBorrowRecordsTheFourthLoanBeforeRefusingIt() {
        // Arrange
        User alice = userService.findUser("Alice");
        for (String isbn : new String[]{"111", "222", "333"}) {
            TestData.addBook(isbn).borrow(alice);
        }
        Book fourthBook = TestData.addBook("444");

        // Act
        assertThrows(RuntimeException.class, () -> fourthBook.borrow(alice));

        // Assert
        assertEquals(4, alice.getLoans().size());
        assertTrue(fourthBook.isBorrowed());
    }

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
