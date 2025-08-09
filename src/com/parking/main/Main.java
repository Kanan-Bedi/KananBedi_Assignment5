package com.parking.main;

import com.parking.models.Electric;
import com.parking.models.FourWheeler;
import com.parking.models.TwoWheeler;
import com.parking.models.Vehicle;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        com.parking.services.ParkingService parking = new com.parking.services.ParkingService(5);

        Vehicle v1 = new FourWheeler("Kanan", "MH15AB1234", "9876543210");
        Vehicle v2 = new Electric("Mrunali", "MH14XY5678", "9856312065");
        Vehicle v3 = new TwoWheeler("Arpita", "DL08ZZ1234", "9875432680");

        parking.vehicleEntry(v1);
        parking.vehicleEntry(v2);
        parking.vehicleEntry(v3);

        Thread.sleep(2000);  // Simulate time passing

        parking.vehicleExit("MH14XY5678");

        parking.showParkedVehicles();
        parking.adminReport();
    }
}
