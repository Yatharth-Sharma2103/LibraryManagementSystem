package com.example.library.model;

import java.util.Objects;

public class Patron {
    private final String patronId;
    private String name;
    private String email;
    private String phone;

    public Patron(String patronId, String name, String email, String phone) {
        this.patronId = requireNonBlank(patronId, "patronId");
        this.name = requireNonBlank(name, "name");
        this.email = requireNonBlank(email, "email");
        this.phone = requireNonBlank(phone, "phone");
    }

    public String getPatronId() {
        return patronId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public void updateContact(String name, String email, String phone) {
        this.name = requireNonBlank(name, "name");
        this.email = requireNonBlank(email, "email");
        this.phone = requireNonBlank(phone, "phone");
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patron patron)) return false;
        return patronId.equals(patron.patronId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patronId);
    }
}
