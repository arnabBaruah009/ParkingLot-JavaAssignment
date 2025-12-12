package org.example.entities;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private List<ParkingFloor> parkingFloors;

    public ParkingLot() {
        this.parkingFloors = new ArrayList<>();
    }

    //    Add a floor
    public void addFloor(ParkingFloor floor) {
        parkingFloors.add(floor);
    }

    //    Get all floors
    public List<ParkingFloor> getAllFloors() {
        return List.copyOf(parkingFloors);
    }
}
