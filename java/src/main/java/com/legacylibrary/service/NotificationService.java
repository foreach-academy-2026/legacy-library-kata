package com.legacylibrary.service;

import com.legacylibrary.domain.Loan;
import com.legacylibrary.domain.User;
import com.legacylibrary.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService implements LoanListener {
    private static final Logger LOG = LoggerFactory.getLogger(NotificationService.class);

    private final UserRepository users;

    public NotificationService(UserRepository users) {
        this.users = users;
    }

    @Override
    public void onBookBorrowed(Loan loan) {
        for (User user : users.findAll()) {
            LOG.info("Notify {}: '{}' was borrowed by {}",
                    user.getName(), loan.getBook().getTitle(), loan.getUser().getName());
        }
    }
}
