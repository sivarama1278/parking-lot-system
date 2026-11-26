
package com.parkinglot.services;

import com.parkinglot.enums.SpotStatus;
import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.TicketStatus;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.models.*;
import com.parkinglot.strategies.PricingStrategyFactory;
import org.junit.jupiter.api.Test;

import com.parkinglot.exceptions.ParkingSpotNotAvailableException;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ParkingServiceTest {

    @Test
    void shouldParkAndUnparkVehicleSuccessfully() {

        // Arrange
        ParkingLot parkingLot = new ParkingLot(
                "PL1",
                "City Parking",
                "Hyderabad"
        );

        ParkingFloor floor = new ParkingFloor(1);

        ParkingSpot spot = new ParkingSpot(
                1,
                SpotType.COMPACT
        );

        floor.addParkingSpot(spot);
        parkingLot.addFloor(floor);

        PricingStrategyFactory factory = new PricingStrategyFactory();

        ParkingService parkingService =
                new ParkingService(parkingLot, factory);

        Vehicle vehicle = new Vehicle(
                "AP05AB1234",
                VehicleType.CAR
        );

        // Act - Park vehicle
        ParkingTicket ticket = parkingService.parkVehicle(vehicle);

        // Assert - Parking
        assertNotNull(ticket);
        assertEquals(TicketStatus.ACTIVE, ticket.getStatus());
        assertEquals(SpotStatus.OCCUPIED, spot.getStatus());

        // Act - Unpark vehicle
        ParkingTicket completedTicket =
                parkingService.unparkVehicle(ticket.getTicketId());

        // Assert - Unparking
        assertEquals(TicketStatus.COMPLETED, completedTicket.getStatus());
        assertNotNull(completedTicket.getExitTime());
        assertEquals(SpotStatus.AVAILABLE, spot.getStatus());
    }


    @Test
    void shouldRejectParkingWhenNoSuitableSpotIsAvailable() {

        // Arrange
        ParkingLot parkingLot = new ParkingLot(
                "PL1",
                "City Parking",
                "Hyderabad"
        );

        ParkingFloor floor = new ParkingFloor(1);

        // Only motorcycle spot available
        ParkingSpot spot = new ParkingSpot(
                1,
                SpotType.MOTORCYCLE
        );

        floor.addParkingSpot(spot);
        parkingLot.addFloor(floor);

        ParkingService parkingService =
                new ParkingService(
                        parkingLot,
                        new PricingStrategyFactory()
                );

        Vehicle car = new Vehicle(
                "AP05AB1234",
                VehicleType.CAR
        );

        // Act and Assert
        assertThrows(
                ParkingSpotNotAvailableException.class,
                () -> parkingService.parkVehicle(car)
        );
    }

}
