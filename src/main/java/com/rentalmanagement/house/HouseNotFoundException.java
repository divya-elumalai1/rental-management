package com.rentalmanagement.house;

public class HouseNotFoundException extends RuntimeException {
    public HouseNotFoundException(Long id) {
        super("House not found: " + id);
    }
}
