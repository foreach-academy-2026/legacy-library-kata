package com.legacylibrary;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Étape 4 · Le nombre maximum d'emprunts selon le type d'utilisateur.
 */
class LoanLimitsTest {

    private final BookRepository books = new InMemoryBookRepository();
    private final UserRepository users = new InMemoryUserRepository();
    private final TestData testData = new TestData(books, users);
    private final BookService bookService = new BookService(books);
    private final UserService userService = new UserService(users);
    private final LoanService loanService = new LoanService(bookService, userService, List.of());


    @Test
    @DisplayName("un étudiant peut emprunter 3 livres")
    void aStudentCanBorrowThreeBooks() {
        // Arrange : Alice est étudiante ; on ajoute 3 livres à la bibliothèque
        testData.addBook("111");
        testData.addBook("222");
        testData.addBook("333");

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
        testData.addBook("444");

        // Act & Assert
        assertThrows(LoanRefusedException.class, () -> loanService.createLoan("444", "Alice"));
    }

    @Test
    @DisplayName("un enseignant peut emprunter 5 livres")
    void aTeacherCanBorrowFiveBooks() {
        // Arrange : Bob (enseignant) a déjà 4 emprunts
        borrowNewBooks("Bob", 4);
        testData.addBook("555");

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
        testData.addBook("666");

        // Act & Assert
        assertThrows(LoanRefusedException.class, () -> loanService.createLoan("666", "Bob"));
    }

    @Test
    @DisplayName("un invité ne peut emprunter qu'un seul livre")
    void aGuestCanBorrowOnlyOneBook() {
        // Arrange : Gaston (invité) a déjà 1 emprunt
        testData.addUser("Gaston", "GUEST");
        borrowNewBooks("Gaston", 1);
        testData.addBook("222");

        // Act & Assert
        assertThrows(LoanRefusedException.class, () -> loanService.createLoan("222", "Gaston"));
    }

    @Test
    @DisplayName("un bibliothécaire ne peut pas emprunter un 11e livre")
    void aLibrarianCannotBorrowAnEleventhBook() {
        // Arrange : Lucie (bibliothécaire) a déjà 10 emprunts
        testData.addUser("Lucie", "LIBRARIAN");
        borrowNewBooks("Lucie", 10);
        testData.addBook("011");

        // Act & Assert
        assertThrows(LoanRefusedException.class, () -> loanService.createLoan("011", "Lucie"));
    }

    @Test
    @DisplayName("un emprunt refusé laisse le livre disponible")
    void aRefusedLoanLeavesTheBookAvailable() {
        // Arrange : Alice (étudiante) a déjà 3 emprunts
        borrowNewBooks("Alice", 3);
        Book fourthBook = testData.addBook("444");

        // Act
        assertThrows(LoanRefusedException.class, () -> loanService.createLoan("444", "Alice"));

        // Assert
        assertFalse(fourthBook.isBorrowed());
    }

    private void borrowNewBooks(String userName, int count) {
        for (int i = 0; i < count; i++) {
            String isbn = "limit-" + i;
            testData.addBook(isbn);
            loanService.createLoan(isbn, userName);
        }
    }
}
