package com.legacylibrary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Partie 1B · Tests de caractérisation : ils décrivent ce que fait le code aujourd'hui,
 * même quand c'est étrange (marqué « BUG ? »).
 */
class CharacterizationTest {

    private final LibraryManager manager = new LibraryManager();

    @BeforeEach
    void resetDatabase() {
        DatabaseHelper.reset();
    }

    @Test
    @DisplayName("BUG ? doStuff laisse un invité dépasser sa limite d'un emprunt")
    void doStuffLetsAGuestExceedTheLimit() {
        // Arrange
        TestData.addUser("Gaston", "GUEST");
        TestData.addBook("111");
        TestData.addBook("222");
        manager.doStuff("111", "Gaston");

        // Act
        manager.doStuff("222", "Gaston");

        // Assert
        assertEquals(2, manager.listLoansFor("Gaston").size());
    }

    @Test
    @DisplayName("BUG ? processLoan ignore les limites d'emprunt")
    void processLoanIgnoresLoanLimits() {
        // Arrange : Alice (étudiante) a déjà 3 emprunts
        for (String isbn : new String[]{"111", "222", "333", "444"}) {
            TestData.addBook(isbn);
        }
        manager.createLoan("111", "Alice");
        manager.createLoan("222", "Alice");
        manager.createLoan("333", "Alice");

        // Act
        manager.processLoan("444", "Alice");

        // Assert
        assertEquals(4, manager.listLoansFor("Alice").size());
    }

    @Test
    @DisplayName("BUG ? processLoan prête un livre numérique")
    void processLoanLendsAnEBook() {
        // Arrange : « Effective Java » (999-888) est un livre numérique

        // Act
        assertDoesNotThrow(() -> manager.processLoan("999-888", "Alice"));

        // Assert
        assertTrue(manager.findBook("999-888").isBorrowed());
    }

    @Test
    @DisplayName("BUG ? Book.borrow refuse le 4e emprunt d'un étudiant mais l'enregistre quand même")
    void bookBorrowRecordsTheFourthLoanBeforeRefusingIt() {
        // Arrange
        User alice = manager.findUser("Alice");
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
        Loan loan = manager.createLoan("123-456", "alice");

        // Assert
        assertNull(loan);
    }
}
