package com.parkinglot.LookupStrategy;

import java.util.List;

import com.parkinglot.Entity.ParkingSpot;

public class RandomSpotLookupStrategy implements ParkingSpotLookupStrategy {

    @Override
    public ParkingSpot selectSpot(List<ParkingSpot> spots) {
        for (ParkingSpot spot : spots) {
            if (spot.isSpotFree()) {
                return spot;
            }
        }
        return null;
    }

}
