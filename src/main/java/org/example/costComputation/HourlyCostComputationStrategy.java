package org.example.costComputation;

import org.example.constants.VehicleType;
import org.example.parkingTicket.ParkingTicket;

public class HourlyCostComputationStrategy implements ParkingCostComputationStrategy {

    private static final double BASE_COST = 50;

    private double getHourlyPrice(VehicleType vehicleType) {
        return switch (vehicleType) {
            case VehicleType.CAR -> 10;
            case VehicleType.TRUCK, VehicleType.BUS -> 20;
        };
    }

    @Override
    public double computeCost(ParkingTicket ticket) {
        return BASE_COST + (getHourlyPrice(ticket.getVehicle().getType()) * ticket.getHoursparked());
    }
}
