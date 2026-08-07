package com.example.library.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PatronNotificationObserver implements BookAvailabilityObserver {
    private static final Logger logger = LoggerFactory.getLogger(PatronNotificationObserver.class);

    @Override
    public void onBookAvailable(String patronId, String isbn) {
        logger.info("Notification sent to patron {} for book {}", patronId, isbn);
    }
}
