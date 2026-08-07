package com.example.library.observer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

public class NotificationService implements BookAvailabilitySubject {
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);
    private final List<BookAvailabilityObserver> observers = new ArrayList<>();

    @Override
    public void addObserver(BookAvailabilityObserver observer) {
        observers.add(observer);
    }

    @Override
    public void notifyBookAvailable(String patronId, String isbn) {
        logger.info("Notifying patron {} that book {} is available", patronId, isbn);
        observers.forEach(observer -> observer.onBookAvailable(patronId, isbn));
    }
}
