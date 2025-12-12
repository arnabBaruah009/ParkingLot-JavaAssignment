package org.example.entities;

import org.example.constants.ParkingSpotType;

import java.util.*;

public class ParkingFloor {
    private final String id;
    private final Map<ParkingSpotType, Set<ParkingSpot>> parkingSpots;
    private boolean underMaintenance;

    public ParkingFloor(String id) {
        this.id = id;
        this.parkingSpots = new HashMap<>();
        for (ParkingSpotType type : ParkingSpotType.values()) {
            parkingSpots.put(type, new HashSet<>());
        }
        this.underMaintenance = false;
    }

    public String getId() {
        return id;
    }

    public boolean isUnderMaintenance() {
        return underMaintenance;
    }

    public void setUnderMaintenance(boolean underMaintenance) {
        this.underMaintenance = underMaintenance;
    }

    //    Add spot to floor
    public void addSpot(ParkingSpot spot) {
        parkingSpots.get(spot.getType()).add(spot);
    }

    //    All spots on this floor
    public Set<ParkingSpot> getAllSpots() {
        Set<ParkingSpot> allSpots = new HashSet<>();
        for (Set<ParkingSpot> spotSet : parkingSpots.values()) {
            allSpots.addAll(spotSet);
        }
        return allSpots;
    }

    //    All available spots of a given type on this floor
    public Set<ParkingSpot> getAllAvailableSpotsByType(ParkingSpotType type) {
        if (underMaintenance) return Collections.emptySet();
        Set<ParkingSpot> availableSpots = new HashSet<>();
        for (ParkingSpot spot : parkingSpots.get(type)) {
            if (!spot.isOccupied()) availableSpots.add(spot);
        }
        return availableSpots;
    }

    //    Get spot by id
    public ParkingSpot getSpotById(String id) {
        for (Set<ParkingSpot> spotSet : parkingSpots.values()) {
            for (ParkingSpot spot : spotSet) {
                if (spot.getId().equals(id)) return spot;
            }
        }
        return null;
    }

    //    Get available spot by vehicle type
    public ParkingSpot getAvailableSpotByVehicle(Vehicle vehicle) {
        if (underMaintenance) return null;
        for (Map.Entry<ParkingSpotType, Set<ParkingSpot>> entry : parkingSpots.entrySet()) {
            for (ParkingSpot spot : entry.getValue()) {
                if (spot.canFitVehicle(vehicle)) return spot;
            }
        }
        return null;
    }

    //    Check if floor is full
    public boolean isFull() {
        for (Set<ParkingSpot> spotSet : parkingSpots.values()) {
            for (ParkingSpot spot : spotSet) {
                if (!spot.isOccupied()) return false;
            }
        }
        return true;
    }
}
