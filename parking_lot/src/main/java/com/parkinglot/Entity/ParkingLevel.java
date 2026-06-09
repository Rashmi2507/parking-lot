package com.parkinglot.Entity;

import java.util.Map;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.spotManger.ParkingSpotManager;

public class ParkingLevel {
    private int levelNumber;
    private Map<VehicleType, ParkingSpotManager> parkingSpotManagers;

    public ParkingLevel(int levelNumber, Map<VehicleType, ParkingSpotManager> parkingSpotManagers) {
        this.levelNumber = levelNumber;
        this.parkingSpotManagers = parkingSpotManagers;
    }

    public boolean hasAvailability(VehicleType vehicleType) {
        ParkingSpotManager manager = parkingSpotManagers.get(vehicleType);
        return manager != null && manager.hasFreeSpot();
    }

    public ParkingSpot park(VehicleType vehicleType) {
        ParkingSpotManager manager = parkingSpotManagers.get(vehicleType);
        if (manager == null) {
            throw new IllegalArgumentException("No parking manager for vehicle type: " + vehicleType);
        }
        return manager.park();
    }

    public void unPark(VehicleType vehicleType, ParkingSpot parkingSpot) {
        ParkingSpotManager manager = parkingSpotManagers.get(vehicleType);
        if (manager != null) {
            manager.unPark(parkingSpot);
        }
    }

    public int getLevelNumber() {
        return levelNumber;
    }
}
