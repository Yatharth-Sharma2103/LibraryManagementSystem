package com.example.library.model;

public class LibraryBranch {
    private final String branchId;
    private final String name;
    private final String location;

    public LibraryBranch(String branchId, String name, String location) {
        this.branchId = requireNonBlank(branchId, "branchId");
        this.name = requireNonBlank(name, "name");
        this.location = requireNonBlank(location, "location");
    }

    public String getBranchId() {
        return branchId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value.trim();
    }
}
