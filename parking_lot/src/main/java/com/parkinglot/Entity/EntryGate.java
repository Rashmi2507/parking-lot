package com.parkinglot.Entity;

public class EntryGate {
    public Ticket enter(ParkingBuilding builing, Vehicle vehicle) {
        return builing.allocate(vehicle);
    }
}
