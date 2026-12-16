package com.legacylibrary;

import com.legacylibrary.api.LibraryController;
import com.legacylibrary.api.LoanDto;
import com.legacylibrary.api.LoanRequest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LibraryControllerTest {

    private final TestLibrary library = new TestLibrary();
    private final LibraryController controller =
            new LibraryController(library.loanService, library.bookService, library.userService);

    @Test
    void createsALoanAndListsIt() {
        LoanDto loan = controller.createLoan(new LoanRequest("123-456", "Alice"));

        assertEquals("123-456", loan.book().isbn());
        assertEquals("Alice", loan.user().name());
        assertTrue(loan.book().borrowed());

        List<LoanDto> loans = controller.getUserLoans("Alice");
        assertEquals(1, loans.size());
        assertEquals("123-456", loans.get(0).book().isbn());
    }
}
