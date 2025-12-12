package org.example.displayPanels;

import org.example.parkingTicket.ParkingTicket;

public class ExitDisplayPanel {
    public void displayExit(ParkingTicket ticket) {
        System.out.println("Vehicle exited: " + ticket.getVehicle().getId());
    }

    public void displayCost(ParkingTicket ticket, double cost) {
        System.out.println("Total cost for vehicle " + ticket.getVehicle().getId() + ": ₹" + cost);
    }

    public void displayError(String message) {
        System.out.println(message);
    }
}
