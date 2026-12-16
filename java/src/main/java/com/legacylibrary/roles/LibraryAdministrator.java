package com.legacylibrary.roles;

/** ISP : actions réservées au bibliothécaire. */
public interface LibraryAdministrator {
    void approveExtension();

    void banUser();
}
