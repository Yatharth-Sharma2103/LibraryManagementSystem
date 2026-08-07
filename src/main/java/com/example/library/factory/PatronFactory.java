package com.example.library.factory;

import com.example.library.model.Patron;

public class PatronFactory {
    public Patron create(String patronId, String name, String email, String phone) {
        return new Patron(patronId, name, email, phone);
    }
}
