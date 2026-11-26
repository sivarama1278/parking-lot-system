
package com.parkinglot.models;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParkingLotTest {

    @Test
    void shouldCalculateTotalAvailableSpotsAcrossFloors() {

        // Arrange
        ParkingLot parkingLot = new ParkingLot(
                "PL1",
                "City Parking",
                "Hyderabad"
        );

        ParkingFloor floor1 = new ParkingFloor(1);
        ParkingFloor floor2 = new ParkingFloor(2);

        ParkingSpot spot1 = new ParkingSpot(1, SpotType.COMPACT);
        ParkingSpot spot2 = new ParkingSpot(2, SpotType.LARGE);
        ParkingSpot spot3 = new ParkingSpot(3, SpotType.MOTORCYCLE);

        floor1.addParkingSpot(spot1);
        floor1.addParkingSpot(spot2);
        floor2.addParkingSpot(spot3);

        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        Vehicle vehicle = new Vehicle(
                "AP05AB1234",
                VehicleType.CAR
        );

        spot1.parkVehicle(vehicle);

        // Act
        int availableSpots = parkingLot.getTotalAvailableSpots();

        // Assert
        assertEquals(2, availableSpots);
    }
}
