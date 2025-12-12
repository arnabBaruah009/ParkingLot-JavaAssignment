package org.example.costComputation;

import org.example.constants.VehicleType;
import org.example.parkingTicket.ParkingTicket;

public class FixedCostComputationStrategy implements ParkingCostComputationStrategy {

    private static final double BASE_COST = 100;

    //    Fixed cost based on vehicla type
    private double getFixedPrice(VehicleType vehicleType) {
        return switch (vehicleType) {
            case VehicleType.CAR -> 50;
            case VehicleType.TRUCK, VehicleType.BUS -> 100;
        };
    }

    @Override
    public double computeCost(ParkingTicket ticket) {
        return BASE_COST + getFixedPrice(ticket.getVehicle().getType());
    }
}
