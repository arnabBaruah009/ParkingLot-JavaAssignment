package org.example.parkingStrategy;

import org.example.entities.ParkingFloor;
import org.example.entities.ParkingLot;
import org.example.entities.ParkingSpot;
import org.example.entities.Vehicle;

public class NearestParkingStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findSpot(Vehicle vehicle, ParkingLot parkingLot) {
        for (ParkingFloor floor : parkingLot.getAllFloors()) {
            if (floor.isUnderMaintenance()) continue;
            return floor.getAvailableSpotByVehicle(vehicle);
        }
        return null;
    }
}
