package com.legacylibrary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.fail;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;


/**
 * Étape 3 · Emprunter un livre avec createLoan.
 */
class LoanTest {

    private final LibraryManager manager = new LibraryManager();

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
        Loan loan = manager.createLoan("123-456", "Alice");

        // Assert
        assertNotNull(loan);
        assertEquals("123-456", loan.book.isbn);
        assertEquals("Alice", loan.user.name);
    }

    @Test
    @DisplayName("le livre emprunté n'est plus disponible")
    void theBorrowedBookIsNoLongerAvailable() {
        // Arrange
        manager.createLoan("123-456", "Alice");

        // Act
        Book book = manager.findBook("123-456");

        // Assert
        assertTrue(book.isBorrowed);
    }

    @Test
    @DisplayName("l'emprunt apparaît dans la liste des emprunts de l'utilisateur")
    void theLoanAppearsInTheUserLoans() {
        // Arrange
        manager.createLoan("123-456", "Alice");

        // Act
        List<Loan> loans = manager.listLoansFor("Alice");

        // Assert
        assertEquals(1, loans.size());
        assertEquals("123-456", loans.get(0).book.isbn);
    }

    @Test
    @DisplayName("la date de retour est dans 14 jours")
    void theBookIsDueInFourteenDays() {
        // Arrange

        // Act
        Loan loan = manager.createLoan("123-456", "Alice");

        // Assert
        assertEquals(LocalDate.now().plusDays(14), loan.dueDate);
    }

    @Test
    @DisplayName("refuse d'emprunter un livre inconnu")
    void refusesAnUnknownBook() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @DisplayName("refuse un emprunt pour un utilisateur inconnu")
    void refusesAnUnknownUser() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @DisplayName("refuse d'emprunter un livre déjà emprunté")
    void refusesABookAlreadyBorrowed() {
        // À vous de jouer !
        fail("Test à écrire");
    }

    @Test
    @DisplayName("refuse de prêter un livre numérique")
    void refusesToLendAnEBook() {
        // À vous de jouer !
        fail("Test à écrire");
    }
}
