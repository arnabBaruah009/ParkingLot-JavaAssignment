package org.example.panels;

import org.example.costComputation.ParkingCostComputationStrategy;
import org.example.displayPanels.ExitDisplayPanel;
import org.example.entities.ParkingLot;
import org.example.parkingTicket.ParkingTicket;
import org.example.payment.ProcessPayment;

public class ExitPanel {
    private final ExitDisplayPanel exitDisplayPanel;
    private ParkingCostComputationStrategy costComputationStrategy;
    private ProcessPayment processPayment;

    public ExitPanel(ParkingCostComputationStrategy costComputationStrategy, ProcessPayment processPayment) {
        this.exitDisplayPanel = new ExitDisplayPanel();
        this.costComputationStrategy = costComputationStrategy;
        this.processPayment = processPayment;
    }

    public void changeCostComputingStrategy(ParkingCostComputationStrategy newCostComputingStrategy) {
        this.costComputationStrategy = newCostComputingStrategy;
    }

    public void unParkVehicle(ParkingTicket ticket, ParkingLot parkingLot) {
        if (ticket == null || ticket.getSpot() == null) return;

//        Unpark vehicle
        double cost = costComputationStrategy.computeCost(ticket);
        exitDisplayPanel.displayCost(ticket, cost);
        ticket.getSpot().removeVehicle();

//        Process payment
        boolean paymentSuccess = processPayment.processPayment(cost);
        if (paymentSuccess) {
            exitDisplayPanel.displayExit(ticket);
        } else {
            exitDisplayPanel.displayError("Payment failed");
        }
    }
}
