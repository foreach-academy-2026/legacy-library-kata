package com.legacylibrary.roles;

/** ISP : ce que fait un emprunteur (étudiant, enseignant, invité…). */
public interface Borrower {
    void borrow();

    void returnBook();

    void reserve();

    void cancelReservation();

    void requestExtension();
}
