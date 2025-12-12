package org.example.costComputation;

import org.example.parkingTicket.ParkingTicket;

public interface ParkingCostComputationStrategy {
    double computeCost(ParkingTicket ticket);
}
