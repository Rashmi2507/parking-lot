package com.parkinglot.Entity;

import com.parkinglot.payment.Payment;
import com.parkinglot.pricing.CostComputation;

public class ExitGate {
    private CostComputation costComputation;

    public ExitGate(CostComputation costComputation) {
        this.costComputation = costComputation;
    }

    public void completeExit(ParkingBuilding building, Ticket ticket, Payment payment) {
        double amount = calculatePrice(ticket);
        boolean success = payment.pay(amount);
        if (!success) {
            throw new RuntimeException("Payment failed!");
        }
        building.release(ticket);
        System.out.println("Exit Successful. Gate opened");
    }

    private double calculatePrice(Ticket ticket) {
        return costComputation.calculate(ticket);
    }
}
