package com.parkinglot.models;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.enums.SpotStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ParkingFloorTest {

    @Test
    void shouldCountAvailableSpotsCorrectly(){

        //Arrange
        ParkingFloor floor = new ParkingFloor(1);

        ParkingSpot spot1 = new ParkingSpot(1, SpotType.MOTORCYCLE);
        ParkingSpot spot2 = new ParkingSpot(2, SpotType.COMPACT);
        ParkingSpot spot3 = new ParkingSpot(3, SpotType.LARGE);

        floor.addParkingSpot(spot1);
        floor.addParkingSpot(spot2);
        floor.addParkingSpot(spot3);

        Vehicle vehicle = new Vehicle("AP05AB1234", VehicleType.CAR);
        spot2.parkVehicle(vehicle);

        //Act
        int availableCount = floor.getAvailableSpotCount();

        //Assert
        assertEquals(2, availableCount);
    }
}
