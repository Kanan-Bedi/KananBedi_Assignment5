package com.parking.models;

public class Electric extends Vehicle {
    public Electric(String owner, String number, String mobile) {
        super(owner, number, mobile);
    }

    @Override
    public double calculateFee(long durationInMinutes) {
        return 15 + (durationInMinutes / 60) * 10; // Discounted
    }
}