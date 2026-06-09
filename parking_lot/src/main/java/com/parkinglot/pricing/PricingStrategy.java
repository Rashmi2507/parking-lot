package com.parkinglot.pricing;

import com.parkinglot.Entity.Ticket;

public interface PricingStrategy {
    double calculate(Ticket ticket);
}
