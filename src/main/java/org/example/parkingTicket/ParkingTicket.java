package org.example.parkingTicket;

import org.example.entities.ParkingSpot;
import org.example.entities.Vehicle;

import java.util.Date;

public class ParkingTicket {
    private final String id;
    private final Vehicle vehicle;
    private final ParkingSpot spot;
    private final long entryTime;

    public ParkingTicket(String id, Vehicle vehicle, ParkingSpot spot) {
        this.id = id;
        this.vehicle = vehicle;
        this.spot = spot;
        this.entryTime = new Date().getTime();
    }

    public String getId() {
        return id;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public long getEntryTime() {
        return entryTime;
    }

    public void printTicket() {
        System.out.println("Parking Ticket: " + id + ", Vehicle: " + vehicle.getId() + ", Spot: " + spot.getId());
    }

    public double getHoursparked() {
        return (double) (new Date().getTime() - entryTime) / (1000 * 60 * 60);
    }
}
