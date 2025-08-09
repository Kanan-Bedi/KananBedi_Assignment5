package com.parking.models;

import java.time.LocalDateTime;

public class ParkingDetails {
    private Vehicle vehicle;
    private String slotId;
    private LocalDateTime entryTime;

    public ParkingDetails(Vehicle vehicle, String slotId, LocalDateTime entryTime) {
        this.vehicle = vehicle;
        this.slotId = slotId;
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getSlotId() {
        return slotId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setSlotId(String slotId) {
        this.slotId = slotId;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }
}