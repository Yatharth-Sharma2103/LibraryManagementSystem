package com.example.library.model;

import java.time.LocalDateTime;

public class Reservation {
    private final String reservationId;
    private final String isbn;
    private final String patronId;
    private final LocalDateTime reservedAt;

    public Reservation(String reservationId, String isbn, String patronId, LocalDateTime reservedAt) {
        this.reservationId = reservationId;
        this.isbn = isbn;
        this.patronId = patronId;
        this.reservedAt = reservedAt;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getPatronId() {
        return patronId;
    }

    public LocalDateTime getReservedAt() {
        return reservedAt;
    }
}
