package com.example.library.repository;

import com.example.library.model.Reservation;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository {
    void save(Reservation reservation);

    List<Reservation> findByIsbn(String isbn);

    Optional<Reservation> popNextReservation(String isbn);
}
