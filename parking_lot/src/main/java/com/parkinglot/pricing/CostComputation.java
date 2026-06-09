package com.parkinglot.pricing;

import com.parkinglot.Entity.Ticket;

public class CostComputation {
    private PricingStrategy pricingStrategy;

    public CostComputation(PricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    public double calculate(Ticket ticket) {
        return pricingStrategy.calculate(ticket);
    }
}
