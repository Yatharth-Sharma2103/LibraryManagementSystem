package com.example.library.repository.impl;

import com.example.library.model.Patron;
import com.example.library.repository.PatronRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryPatronRepository implements PatronRepository {
    private final Map<String, Patron> patrons = new HashMap<>();

    @Override
    public void save(Patron patron) {
        patrons.put(patron.getPatronId(), patron);
    }

    @Override
    public Optional<Patron> findById(String patronId) {
        return Optional.ofNullable(patrons.get(patronId));
    }

    @Override
    public List<Patron> findAll() {
        return new ArrayList<>(patrons.values());
    }
}
