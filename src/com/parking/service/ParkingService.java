package com.parking.services;

import com.parking.exceptions.*;
import com.parking.models.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class ParkingService {
    private Map<String, ParkingDetails> parkedVehicles = new HashMap<>();
    private Set<String> allVehicleNumbers = new HashSet<>();
    private Queue<String> availableSlots = new LinkedList<>();
    private List<ParkingDetails> parkingHistory = new ArrayList<>();

    private final Pattern vehicleNumberPattern = Pattern.compile("[A-Z]{2}[0-9]{2}[A-Z]{2}[0-9]{4}");
    private final Pattern mobileNumberPattern = Pattern.compile("[0-9]{10}");
    private final Pattern namePattern = Pattern.compile("[A-Za-z ]+");

    public ParkingService(int totalSlots) {
        for (int i = 1; i <= totalSlots; i++) {
            availableSlots.offer("P" + i);
        }
    }

    public void vehicleEntry(Vehicle vehicle) {
        validate(vehicle);

        if (allVehicleNumbers.contains(vehicle.getVehicleNumber())) {
            throw new RuntimeException("Vehicle already parked.");
        }

        if (availableSlots.isEmpty()) {
            throw new ParkingLotFullException("Parking Lot is Full.");
        }

        String slot = availableSlots.poll();
        LocalDateTime entryTime = LocalDateTime.now();

        ParkingDetails details = new ParkingDetails(vehicle, slot, entryTime);
        parkedVehicles.put(vehicle.getVehicleNumber(), details);
        allVehicleNumbers.add(vehicle.getVehicleNumber());

        System.out.println("Vehicle added: " + vehicle + " | Slot: " + slot + " | Entry Time: " + entryTime);
    }

    public void vehicleExit(String vehicleNumber) {
        ParkingDetails details = parkedVehicles.remove(vehicleNumber);

        if (details == null) {
            throw new VehicleNotFoundException("Vehicle not found in parking lot.");
        }

        allVehicleNumbers.remove(vehicleNumber);
        availableSlots.offer(details.getSlotId());
        parkingHistory.add(details);

        LocalDateTime exitTime = LocalDateTime.now();
        Duration duration = Duration.between(details.getEntryTime(), exitTime);
        long minutes = duration.toMinutes();
        double fee = details.getVehicle().calculateFee(minutes);

        System.out.println("Vehicle exited: " + vehicleNumber +
                " | Duration: " + minutes + " mins | Fee: ₹" + fee);
    }

    public void showParkedVehicles() {
        if (parkedVehicles.isEmpty()) {
            System.out.println("No vehicles currently parked.");
        } else {
            System.out.println("Vehicles currently parked:");
            parkedVehicles.values().forEach(p ->
                    System.out.println(p.getVehicle() + " - Since: " + p.getEntryTime().toLocalTime()));
        }
    }

    public void adminReport() {
        System.out.println("\n[Admin Report]");
        System.out.println("- Total Vehicles Parked: " + parkedVehicles.size());

        long electricCount = parkedVehicles.values().stream()
                .filter(p -> p.getVehicle() instanceof Electric)
                .count();

        System.out.println("- Electric Vehicles: " + electricCount);

        long twoWheeler3Hrs = parkedVehicles.values().stream()
                .filter(p -> p.getVehicle() instanceof TwoWheeler)
                .filter(p -> Duration.between(p.getEntryTime(), LocalDateTime.now()).toHours() > 3)
                .count();

        System.out.println("- 2-Wheelers > 3 hours: " + twoWheeler3Hrs);
    }

    private void validate(Vehicle vehicle) {
        if (!vehicleNumberPattern.matcher(vehicle.getVehicleNumber()).matches()) {
            throw new InvalidVehicleNumberException("Invalid vehicle number format.");
        }
        if (!mobileNumberPattern.matcher(vehicle.getMobileNumber()).matches()) {
            throw new InvalidMobileNumberException("Invalid mobile number format.");
        }
        if (!namePattern.matcher(vehicle.getOwnerName()).matches()) {
            throw new RuntimeException("Invalid name (only alphabets allowed).");
        }
    }
}