package com.example.library.observer;

public interface BookAvailabilityObserver {
    void onBookAvailable(String patronId, String isbn);
}
