package com.parking.models;

public class FourWheeler extends Vehicle {
    public FourWheeler(String owner, String number, String mobile) {
        super(owner, number, mobile);
    }

    @Override
    public double calculateFee(long durationInMinutes) {
        return 20 + (durationInMinutes / 60) * 20;
    }
}