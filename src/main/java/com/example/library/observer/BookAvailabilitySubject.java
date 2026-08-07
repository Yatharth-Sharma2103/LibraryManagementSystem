package com.example.library.observer;

public interface BookAvailabilitySubject {
    void addObserver(BookAvailabilityObserver observer);

    void notifyBookAvailable(String patronId, String isbn);
}
