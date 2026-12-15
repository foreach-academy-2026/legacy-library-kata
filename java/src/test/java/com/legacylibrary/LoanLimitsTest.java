package com.legacylibrary;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Étape 4 · Le nombre maximum d'emprunts selon le type d'utilisateur.
 */
class LoanLimitsTest {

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
    @DisplayName("un étudiant peut emprunter 3 livres")
    void aStudentCanBorrowThreeBooks() {
        // Arrange : Alice est étudiante ; on ajoute 3 livres à la bibliothèque
        TestData.addBook("111");
        TestData.addBook("222");
        TestData.addBook("333");

        // Act
        loanService.createLoan("111", "Alice");
        loanService.createLoan("222", "Alice");
        loanService.createLoan("333", "Alice");

        // Assert
        assertEquals(3, loanService.listLoansFor("Alice").size());
    }

    @Test
    @DisplayName("un étudiant ne peut pas emprunter un 4e livre")
    void aStudentCannotBorrowAFourthBook() {
        // Arrange : Alice (étudiante) a déjà 3 emprunts
        borrowNewBooks("Alice", 3);
        TestData.addBook("444");

        // Act & Assert
        assertThrows(RuntimeException.class, () -> loanService.createLoan("444", "Alice"));
    }

    @Test
    @DisplayName("un enseignant peut emprunter 5 livres")
    void aTeacherCanBorrowFiveBooks() {
        // Arrange : Bob (enseignant) a déjà 4 emprunts
        borrowNewBooks("Bob", 4);
        TestData.addBook("555");

        // Act
        loanService.createLoan("555", "Bob");

        // Assert
        assertEquals(5, loanService.listLoansFor("Bob").size());
    }

    @Test
    @DisplayName("un enseignant ne peut pas emprunter un 6e livre")
    void aTeacherCannotBorrowASixthBook() {
        // Arrange : Bob (enseignant) a déjà 5 emprunts
        borrowNewBooks("Bob", 5);
        TestData.addBook("666");

        // Act & Assert
        assertThrows(RuntimeException.class, () -> loanService.createLoan("666", "Bob"));
    }

    @Test
    @DisplayName("un invité ne peut emprunter qu'un seul livre")
    void aGuestCanBorrowOnlyOneBook() {
        // Arrange : Gaston (invité) a déjà 1 emprunt
        TestData.addUser("Gaston", "GUEST");
        borrowNewBooks("Gaston", 1);
        TestData.addBook("222");

        // Act & Assert
        assertThrows(RuntimeException.class, () -> loanService.createLoan("222", "Gaston"));
    }

    @Test
    @DisplayName("un bibliothécaire ne peut pas emprunter un 11e livre")
    void aLibrarianCannotBorrowAnEleventhBook() {
        // Arrange : Lucie (bibliothécaire) a déjà 10 emprunts
        TestData.addUser("Lucie", "LIBRARIAN");
        borrowNewBooks("Lucie", 10);
        TestData.addBook("011");

        // Act & Assert
        assertThrows(RuntimeException.class, () -> loanService.createLoan("011", "Lucie"));
    }

    @Test
    @DisplayName("un emprunt refusé laisse le livre disponible")
    void aRefusedLoanLeavesTheBookAvailable() {
        // Arrange : Alice (étudiante) a déjà 3 emprunts
        borrowNewBooks("Alice", 3);
        Book fourthBook = TestData.addBook("444");

        // Act
        assertThrows(RuntimeException.class, () -> loanService.createLoan("444", "Alice"));

        // Assert
        assertFalse(fourthBook.isBorrowed());
    }

    private void borrowNewBooks(String userName, int count) {
        for (int i = 0; i < count; i++) {
            String isbn = "limit-" + i;
            TestData.addBook(isbn);
            loanService.createLoan(isbn, userName);
        }
    }
}
