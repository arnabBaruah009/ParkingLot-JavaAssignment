package org.example.displayPanels;

import org.example.parkingTicket.ParkingTicket;

public class EntryDisplayPanel {
    public void displayTicket(ParkingTicket ticket) {
        if (ticket != null) {
            System.out.println("Ticket issued: " + ticket.getId() + " at " + ticket.getEntryTime() + " Vehicle: " + ticket.getVehicle().getId());
        } else {
            System.out.println("Ticket not issued");
        }
    }
}
