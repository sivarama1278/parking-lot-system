package com.parkinglot.models;

import com.parkinglot.enums.SpotStatus;
import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

 class ParkingSpotTest {

    @Test
    void shouldParkVehicleSuccessfully(){

        //Arrange
        ParkingSpot spot = new ParkingSpot(1, SpotType.COMPACT);

        Vehicle vehicle = new Vehicle("AP05AB1234", VehicleType.CAR);

        //Act
        boolean result = spot.parkVehicle(vehicle);

        //Assert
        assertTrue(result);
        assertEquals(SpotStatus.OCCUPIED, spot.getStatus());
    }

    @Test
    void shouldRemoveVehicleSuccessfully(){

        //Arrange
        ParkingSpot spot = new ParkingSpot(1, SpotType.COMPACT);

        Vehicle vehicle = new Vehicle("AP05AB1234", VehicleType.CAR);

        spot.parkVehicle(vehicle);

        //Act
        Vehicle removeVehicle = spot.removeVehicle();

        //Assert
        assertEquals(vehicle, removeVehicle);
        assertEquals(SpotStatus.AVAILABLE, spot.getStatus());
    }
}
