package org.example.parkingTicket;

import org.example.entities.ParkingSpot;
import org.example.entities.Vehicle;

import java.util.concurrent.atomic.AtomicInteger;

public class ParkingTicketGenerator {
    private static final AtomicInteger ticketCounter = new AtomicInteger(0);

    public static void resetTicketCounter() {
        ticketCounter.set(0);
    }

    public static int getTicketCounter() {
        return ticketCounter.get();
    }

    public ParkingTicket generateParkingTicket(Vehicle vehicle, ParkingSpot spot) {
        String generatedTicketId = "PT_" + ticketCounter.incrementAndGet();
        return new ParkingTicket(generatedTicketId, vehicle, spot);
    }
}
