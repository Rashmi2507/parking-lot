package com.parkinglot.Entity;

import com.parkinglot.payment.Payment;

public class ParkingLot {
    private ParkingBuilding building;
    private EntryGate entryGate;
    private ExitGate exitGate;

    public ParkingLot(ParkingBuilding building, EntryGate entryGate, ExitGate exitGate) {
        this.building = building;
        this.entryGate = entryGate;
        this.exitGate = exitGate;
    }

    public Ticket vehicleArrives(Vehicle vehicle) {
        return entryGate.enter(building, vehicle);
    }

    public void vehicleExits(Ticket ticket, Payment payment) {
        exitGate.completeExit(building, ticket, payment);
    }
}
