
package com.parkinglot.strategies;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.ParkingTicket;
import com.parkinglot.models.Vehicle;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CarPricingStrategyTest {

    @Test
    void shouldRoundUpParkingDurationToNextHour() {

        // Arrange
        Vehicle vehicle = new Vehicle(
                "AP05AB1234",
                VehicleType.CAR
        );

        ParkingSpot spot = new ParkingSpot(
                1,
                SpotType.COMPACT
        );

        LocalDateTime entryTime =
                LocalDateTime.of(2026, 11, 26, 10, 0);

        LocalDateTime exitTime =
                LocalDateTime.of(2026, 11, 26, 11, 15);

        ParkingTicket ticket = new ParkingTicket(
                "TICKET1",
                vehicle,
                spot,
                entryTime,
                exitTime
        );

        CarPricingStrategy strategy = new CarPricingStrategy();

        // Act
        double fee = strategy.calculateFee(ticket);

        // Assert
        assertEquals(80.0, fee);
    }
}
