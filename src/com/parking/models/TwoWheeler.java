package com.parking.models;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String owner, String number, String mobile) {
        super(owner, number, mobile);
    }

    @Override
    public double calculateFee(long durationInMinutes) {
        return 10 + (durationInMinutes / 60) * 10;
    }
}