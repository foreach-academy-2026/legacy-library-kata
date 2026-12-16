package com.legacylibrary;

import com.legacylibrary.domain.PaperBook;
import com.legacylibrary.domain.UserType;
import com.legacylibrary.exception.LoanLimitExceededException;
import com.legacylibrary.service.LoanService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LoanLimitsTest {

    private final TestLibrary library = new TestLibrary();
    private final LoanService loanService = library.loanService;

    @Test
    @DisplayName("un étudiant peut emprunter 3 livres")
    void aStudentCanBorrowThreeBooks() {
        borrowNewBooks("Alice", 3);

        assertEquals(3, loanCount("Alice"));
    }

    @Test
    @DisplayName("un étudiant ne peut pas emprunter un 4e livre")
    void aStudentCannotBorrowAFourthBook() {
        borrowNewBooks("Alice", 3);
        library.addBook("extra");

        assertThrows(LoanLimitExceededException.class, () -> loanService.createLoan("extra", "Alice"));
        assertEquals(3, loanCount("Alice"));
    }

    @Test
    @DisplayName("un enseignant peut emprunter 5 livres")
    void aTeacherCanBorrowFiveBooks() {
        borrowNewBooks("Bob", 5);

        assertEquals(5, loanCount("Bob"));
    }

    @Test
    @DisplayName("un enseignant ne peut pas emprunter un 6e livre")
    void aTeacherCannotBorrowASixthBook() {
        borrowNewBooks("Bob", 5);
        library.addBook("extra");

        assertThrows(LoanLimitExceededException.class, () -> loanService.createLoan("extra", "Bob"));
        assertEquals(5, loanCount("Bob"));
    }

    @Test
    @DisplayName("un invité ne peut emprunter qu'un seul livre")
    void aGuestCanBorrowOnlyOneBook() {
        library.addUser("Gaston", UserType.GUEST);
        borrowNewBooks("Gaston", 1);
        library.addBook("extra");

        assertEquals(1, loanCount("Gaston"));
        assertThrows(LoanLimitExceededException.class, () -> loanService.createLoan("extra", "Gaston"));
    }

    @Test
    @DisplayName("un bibliothécaire ne peut pas emprunter un 11e livre")
    void aLibrarianCannotBorrowAnEleventhBook() {
        library.addUser("Marie", UserType.LIBRARIAN);
        borrowNewBooks("Marie", 10);
        library.addBook("extra");

        assertEquals(10, loanCount("Marie"));
        assertThrows(LoanLimitExceededException.class, () -> loanService.createLoan("extra", "Marie"));
    }

    @Test
    @DisplayName("un emprunt refusé laisse le livre disponible")
    void aRefusedLoanLeavesTheBookAvailable() {
        borrowNewBooks("Alice", 3);
        PaperBook extra = library.addBook("extra");

        assertThrows(LoanLimitExceededException.class, () -> loanService.createLoan("extra", "Alice"));
        assertFalse(extra.isBorrowed());
    }

    private void borrowNewBooks(String userName, int count) {
        for (int i = 1; i <= count; i++) {
            String isbn = userName + "-" + i;
            library.addBook(isbn);
            loanService.createLoan(isbn, userName);
        }
    }

    private int loanCount(String userName) {
        return library.userService.listLoansFor(userName).size();
    }
}
