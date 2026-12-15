package com.legacylibrary;

public interface ILibraryUser { // not used properly
    void borrow();
    void returnBook();
    void payFine();
    void reserve();
    void cancelReservation();
    void exportCsv();
    void importCsv();
    void requestExtension();
    void approveExtension();
    void banUser();
}
