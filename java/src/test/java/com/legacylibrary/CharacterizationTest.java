package com.legacylibrary;

import com.legacylibrary.domain.BookFactory;
import com.legacylibrary.domain.BookFormat;
import com.legacylibrary.domain.EBook;
import com.legacylibrary.domain.Loan;
import com.legacylibrary.domain.PaperBook;
import com.legacylibrary.domain.User;
import com.legacylibrary.exception.BookAlreadyBorrowedException;
import com.legacylibrary.service.FineService;
import com.legacylibrary.service.LoanListener;
import com.legacylibrary.service.LoanService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CharacterizationTest {

    private final TestLibrary library = new TestLibrary();

    @Test
    @DisplayName("PaperBook.borrow ne vérifie pas les limites : c'est le rôle de LoanService")
    void paperBookBorrowDoesNotCheckTheLoanLimits() {
        User alice = library.user("Alice");

        for (int i = 1; i <= 4; i++) {
            library.addBook("d" + i).borrow(alice);
        }

        assertEquals(4, alice.getLoans().size());
    }

    @Test
    @DisplayName("PaperBook.borrow refuse un livre déjà emprunté, sans rien enregistrer")
    void paperBookBorrowRefusesABookAlreadyBorrowed() {
        User bob = library.user("Bob");
        PaperBook book = library.addBook("111");
        book.borrow(library.user("Alice"));

        assertThrows(BookAlreadyBorrowedException.class, () -> book.borrow(bob));
        assertTrue(bob.getLoans().isEmpty());
    }

    @Test
    @DisplayName("les emprunts d'un utilisateur sont en lecture seule")
    void theUserLoansCannotBeModifiedFromOutside() {
        library.loanService.createLoan("123-456", "Alice");

        assertThrows(UnsupportedOperationException.class, () -> library.user("Alice").getLoans().clear());
    }

    @Test
    @DisplayName("BookFactory crée un livre papier ou un livre numérique selon le format")
    void bookFactoryCreatesTheRightKindOfBook() {
        assertInstanceOf(PaperBook.class, BookFactory.create("T", "A", "1", BookFormat.PAPER));
        assertInstanceOf(EBook.class, BookFactory.create("T", "A", "2", BookFormat.EPUB));
    }

    @Test
    @DisplayName("un livre numérique ne peut pas avoir le format papier")
    void anEBookCannotBePaper() {
        assertThrows(IllegalArgumentException.class, () -> new EBook("T", "A", "1", BookFormat.PAPER));
    }

    @Test
    @DisplayName("les observateurs sont prévenus de chaque emprunt")
    void listenersAreNotifiedOfEachLoan() {
        List<Loan> notified = new ArrayList<>();
        LoanListener listener = notified::add;
        LoanService loanService = new LoanService(library.books, library.users, library.loans, List.of(listener));

        Loan loan = loanService.createLoan("123-456", "Alice");

        assertEquals(List.of(loan), notified);
    }

    @Test
    @DisplayName("l'emprunt est enregistré dans le repository")
    void theLoanIsSaved() {
        Loan loan = library.loanService.createLoan("123-456", "Alice");

        assertSame(loan, library.loans.findAll().get(0));
    }

    @Test
    @DisplayName("pas d'amende quand le tirage est au-dessus de 0,5")
    void noFineWhenTheDrawIsHigh() {
        FineService fineService = new FineService(() -> 0.9);

        assertEquals(0.0, fineService.computeFine());
    }

    @Test
    @DisplayName("une amende de 5 quand le tirage est en dessous de 0,5")
    void fineWhenTheDrawIsLow() {
        FineService fineService = new FineService(() -> 0.1);

        assertEquals(5.0, fineService.computeFine());
    }
}
