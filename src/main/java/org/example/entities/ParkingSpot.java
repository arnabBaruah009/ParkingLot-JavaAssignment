package org.example.entities;

import org.example.constants.ParkingSpotType;
import org.example.constants.VehicleType;

public class ParkingSpot {
    private String id;
    private Vehicle vehicle;
    private boolean occupied;
    private ParkingSpotType type;

    public ParkingSpot(boolean occupied, ParkingSpotType type, String id) {
        this.occupied = occupied;
        this.type = type;
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public ParkingSpotType getType() {
        return type;
    }

    public void parkVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.occupied = true;
    }

    public void removeVehicle() {
        this.vehicle = null;
        this.occupied = false;
    }

    public boolean canFitVehicle(Vehicle vehicle) {
        if(occupied) return false;
        return switch(vehicle.getType()){
            case VehicleType.CAR -> type == ParkingSpotType.SMALL || type == ParkingSpotType.EV;
            case VehicleType.TRUCK, VehicleType.BUS -> type == ParkingSpotType.MEDIUM || type == ParkingSpotType.LARGE;
        };
    }
}
