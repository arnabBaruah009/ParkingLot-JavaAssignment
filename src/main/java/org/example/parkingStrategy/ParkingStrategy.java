package org.example.parkingStrategy;

import org.example.entities.ParkingLot;
import org.example.entities.ParkingSpot;
import org.example.entities.Vehicle;

public interface ParkingStrategy {
    ParkingSpot findSpot(Vehicle vehicle, ParkingLot parkingLot);
}
