package org.example.panels;

import org.example.displayPanels.EntryDisplayPanel;
import org.example.entities.ParkingLot;
import org.example.entities.ParkingSpot;
import org.example.entities.Vehicle;
import org.example.parkingStrategy.ParkingStrategy;
import org.example.parkingTicket.ParkingTicket;
import org.example.parkingTicket.ParkingTicketGenerator;

public class EntryPanel {
    private final ParkingTicketGenerator ticketGenerator;
    private final EntryDisplayPanel entryDisplayPanel;
    private ParkingStrategy parkingStrategy;

    public EntryPanel(ParkingStrategy parkingStrategy) {
        this.ticketGenerator = new ParkingTicketGenerator();
        this.parkingStrategy = parkingStrategy;
        this.entryDisplayPanel = new EntryDisplayPanel();
    }

    public void changeStrategy(ParkingStrategy parkingStrategy) {
        this.parkingStrategy = parkingStrategy;
    }

    public ParkingTicket generateTicket(Vehicle vehicle, ParkingLot parkingLot) {
        ParkingSpot spot = parkingStrategy.findSpot(vehicle, parkingLot);

        ParkingTicket ticket = null;
        if (spot != null) {
            ticket = ticketGenerator.generateParkingTicket(vehicle, spot);
            spot.parkVehicle(vehicle);
        }
        entryDisplayPanel.displayTicket(ticket);
        return ticket;
    }
}
