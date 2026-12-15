package com.legacylibrary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Étape 3 · Emprunter un livre avec createLoan.
 */
class LoanTest {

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
    @DisplayName("un étudiant emprunte un livre disponible")
    void aStudentBorrowsAnAvailableBook() {
        // Arrange : au démarrage, Alice est étudiante et « Clean Code » (123-456) est disponible

        // Act
        Loan loan = loanService.createLoan("123-456", "Alice");

        // Assert
        assertNotNull(loan);
        assertEquals("123-456", loan.getBook().getIsbn());
        assertEquals("Alice", loan.getUser().getName());
    }

    @Test
    @DisplayName("le livre emprunté n'est plus disponible")
    void theBorrowedBookIsNoLongerAvailable() {
        // Arrange : « Clean Code » est disponible

        // Act
        loanService.createLoan("123-456", "Alice");

        // Assert
        assertTrue(bookService.findBook("123-456").isBorrowed());
    }

    @Test
    @DisplayName("l'emprunt apparaît dans la liste des emprunts de l'utilisateur")
    void theLoanAppearsInTheUserLoans() {
        // Arrange : Alice n'a aucun emprunt

        // Act
        loanService.createLoan("123-456", "Alice");

        // Assert
        List<Loan> loans = loanService.listLoansFor("Alice");
        assertEquals(1, loans.size());
        assertEquals("123-456", loans.get(0).getBook().getIsbn());
    }

    @Test
    @DisplayName("la date de retour est dans 14 jours")
    void theBookIsDueInFourteenDays() {
        // Arrange : « Clean Code » est disponible

        // Act
        Loan loan = loanService.createLoan("123-456", "Alice");

        // Assert
        assertEquals(loan.getLoanDate().plusDays(14), loan.getDueDate());
    }

    @Test
    @DisplayName("refuse d'emprunter un livre inconnu")
    void refusesAnUnknownBook() {
        // Arrange : aucun livre n'a l'ISBN 000-000

        // Act
        Loan loan = loanService.createLoan("000-000", "Alice");

        // Assert
        assertNull(loan);
    }

    @Test
    @DisplayName("refuse un emprunt pour un utilisateur inconnu")
    void refusesAnUnknownUser() {
        // Arrange : personne ne s'appelle Zoé

        // Act
        Loan loan = loanService.createLoan("123-456", "Zoé");

        // Assert
        assertNull(loan);
    }

    @Test
    @DisplayName("refuse d'emprunter un livre déjà emprunté")
    void refusesABookAlreadyBorrowed() {
        // Arrange : Bob a déjà emprunté « Clean Code »
        loanService.createLoan("123-456", "Bob");

        // Act
        Loan loan = loanService.createLoan("123-456", "Alice");

        // Assert
        assertNull(loan);
    }

    @Test
    @DisplayName("refuse de prêter un livre numérique")
    void refusesToLendAnEBook() {
        // Arrange : « Effective Java » (999-888) est un livre numérique

        // Act & Assert
        assertThrows(RuntimeException.class, () -> loanService.createLoan("999-888", "Alice"));
    }
}
