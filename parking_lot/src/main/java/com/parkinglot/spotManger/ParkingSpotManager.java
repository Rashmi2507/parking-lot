package com.parkinglot.spotManger;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

import com.parkinglot.Entity.ParkingSpot;
import com.parkinglot.LookupStrategy.ParkingSpotLookupStrategy;

public abstract class ParkingSpotManager {
    private List<ParkingSpot> parkingSpots;
    private ParkingSpotLookupStrategy parkingSpotLookupStrategy;
    private final ReentrantLock lock = new ReentrantLock(true);

    public ParkingSpotManager(List<ParkingSpot> parkingSpots, ParkingSpotLookupStrategy parkingSpotLookupStrategy) {
        this.parkingSpots = parkingSpots;
        this.parkingSpotLookupStrategy = parkingSpotLookupStrategy;
    }

    public ParkingSpot park() {
        lock.lock();
        try {
            ParkingSpot spot = parkingSpotLookupStrategy.selectSpot(parkingSpots);
            if (spot == null)
                return null;

            spot.occupySpot();
            return spot;
        } finally {
            lock.unlock();
        }
    }

    public void unPark(ParkingSpot spot) {
        lock.lock();
        try {
            spot.releaseSpot();
        } finally {
            lock.unlock();
        }
    }

    public boolean hasFreeSpot() {
        lock.lock();
        try {
            return parkingSpots.stream().anyMatch(spot -> spot.isSpotFree());
        } finally {
            lock.unlock();
        }
    }
}
