package com.legacylibrary;

import com.legacylibrary.domain.Loan;
import com.legacylibrary.exception.BookAlreadyBorrowedException;
import com.legacylibrary.exception.BookNotBorrowableException;
import com.legacylibrary.exception.BookNotFoundException;
import com.legacylibrary.exception.UserNotFoundException;
import com.legacylibrary.service.LoanService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoanTest {

    private final TestLibrary library = new TestLibrary();
    private final LoanService loanService = library.loanService;

    @Test
    @DisplayName("un étudiant emprunte un livre disponible")
    void aStudentBorrowsAnAvailableBook() {
        Loan loan = loanService.createLoan("123-456", "Alice");

        assertEquals("123-456", loan.getBook().getIsbn());
        assertEquals("Alice", loan.getUser().getName());
    }

    @Test
    @DisplayName("le livre emprunté n'est plus disponible")
    void theBorrowedBookIsNoLongerAvailable() {
        loanService.createLoan("123-456", "Alice");

        assertTrue(library.isBorrowed("123-456"));
    }

    @Test
    @DisplayName("l'emprunt apparaît dans la liste des emprunts de l'utilisateur")
    void theLoanAppearsInTheUserLoans() {
        Loan loan = loanService.createLoan("123-456", "Alice");

        List<Loan> aliceLoans = library.userService.listLoansFor("Alice");
        assertEquals(1, aliceLoans.size());
        assertSame(loan, aliceLoans.get(0));
    }

    @Test
    @DisplayName("la date de retour est dans 14 jours")
    void theBookIsDueInFourteenDays() {
        Loan loan = loanService.createLoan("123-456", "Alice");

        assertEquals(LocalDate.now().plusDays(14), loan.getDueDate());
    }

    @Test
    @DisplayName("refuse d'emprunter un livre inconnu")
    void refusesAnUnknownBook() {
        assertThrows(BookNotFoundException.class, () -> loanService.createLoan("000-000", "Alice"));
    }

    @Test
    @DisplayName("refuse un emprunt pour un utilisateur inconnu")
    void refusesAnUnknownUser() {
        assertThrows(UserNotFoundException.class, () -> loanService.createLoan("123-456", "Zorro"));
        assertFalse(library.isBorrowed("123-456"));
    }

    @Test
    @DisplayName("refuse d'emprunter un livre déjà emprunté")
    void refusesABookAlreadyBorrowed() {
        loanService.createLoan("123-456", "Alice");

        assertThrows(BookAlreadyBorrowedException.class, () -> loanService.createLoan("123-456", "Bob"));
        assertTrue(library.userService.listLoansFor("Bob").isEmpty());
    }

    @Test
    @DisplayName("refuse de prêter un livre numérique")
    void refusesToLendAnEBook() {
        assertThrows(BookNotBorrowableException.class, () -> loanService.createLoan("999-888", "Alice"));
    }
}
