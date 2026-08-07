package com.example.library.repository.impl;

import com.example.library.model.Reservation;
import com.example.library.repository.ReservationRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Queue;

public class InMemoryReservationRepository implements ReservationRepository {
    private final Map<String, Queue<Reservation>> queueByIsbn = new HashMap<>();

    @Override
    public void save(Reservation reservation) {
        queueByIsbn.computeIfAbsent(reservation.getIsbn(), key -> new LinkedList<>()).offer(reservation);
    }

    @Override
    public List<Reservation> findByIsbn(String isbn) {
        return new ArrayList<>(queueByIsbn.getOrDefault(isbn, new LinkedList<>()));
    }

    @Override
    public Optional<Reservation> popNextReservation(String isbn) {
        Queue<Reservation> queue = queueByIsbn.get(isbn);
        if (queue == null || queue.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(queue.poll());
    }
}
