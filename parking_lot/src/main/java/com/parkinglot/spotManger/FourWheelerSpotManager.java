package com.parkinglot.spotManger;

import java.util.List;

import com.parkinglot.Entity.ParkingSpot;
import com.parkinglot.LookupStrategy.ParkingSpotLookupStrategy;

public class FourWheelerSpotManager extends ParkingSpotManager {

    public FourWheelerSpotManager(List<ParkingSpot> parkingSpots, ParkingSpotLookupStrategy parkingSpotLookupStrategy) {
        super(parkingSpots, parkingSpotLookupStrategy);
    }

}
