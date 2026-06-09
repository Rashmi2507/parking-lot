package com.parkinglot;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.parkinglot.Entity.EntryGate;
import com.parkinglot.Entity.ExitGate;
import com.parkinglot.Entity.ParkingBuilding;
import com.parkinglot.Entity.ParkingLevel;
import com.parkinglot.Entity.ParkingLot;
import com.parkinglot.Entity.ParkingSpot;
import com.parkinglot.Entity.Ticket;
import com.parkinglot.Entity.Vehicle;
import com.parkinglot.LookupStrategy.ParkingSpotLookupStrategy;
import com.parkinglot.LookupStrategy.RandomSpotLookupStrategy;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.payment.CashPayment;
import com.parkinglot.payment.UpiPayment;
import com.parkinglot.pricing.CostComputation;
import com.parkinglot.pricing.FixedPricingStrategy;
import com.parkinglot.spotManger.FourWheelerSpotManager;
import com.parkinglot.spotManger.ParkingSpotManager;
import com.parkinglot.spotManger.TwoWheelerSpotManager;

public class ParkingLotClient {
    public static void main(String[] args) {
        ParkingSpotLookupStrategy strategy = new RandomSpotLookupStrategy();

        Map<VehicleType, ParkingSpotManager> levelOneManagers = new HashMap<>();
        levelOneManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L1-S1"),
                        new ParkingSpot("L1-S2")), strategy));

        levelOneManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L1-S3")), strategy));

        ParkingLevel level1 = new ParkingLevel(
                1, levelOneManagers);

        Map<VehicleType, ParkingSpotManager> levelTwoManagers = new HashMap<>();
        levelTwoManagers.put(VehicleType.TWO_WHEELER,
                new TwoWheelerSpotManager(List.of(new ParkingSpot("L2-S1")), strategy));

        levelTwoManagers.put(VehicleType.FOUR_WHEELER,
                new FourWheelerSpotManager(List.of(new ParkingSpot("L2-S2"),
                        new ParkingSpot("L2-S3")), strategy));

        ParkingLevel level2 = new ParkingLevel(
                2, levelTwoManagers);

        ParkingBuilding parkingBuilding = new ParkingBuilding(
                List.of(level1, level2));

        ParkingLot parkingLot = new ParkingLot(
                parkingBuilding,
                new EntryGate(),
                new ExitGate(new CostComputation(new FixedPricingStrategy())));

        Vehicle bike = new Vehicle("BIKE-101", VehicleType.TWO_WHEELER);
        Vehicle car = new Vehicle("CAR-201", VehicleType.FOUR_WHEELER);

        Ticket t1 = parkingLot.vehicleArrives(bike);
        Ticket t2 = parkingLot.vehicleArrives(car);

        parkingLot.vehicleExits(t2, new CashPayment());
        parkingLot.vehicleExits(t2, new UpiPayment());

    }
}