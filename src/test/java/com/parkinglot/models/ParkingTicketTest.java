package com.parkinglot.models;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.TicketStatus;
import com.parkinglot.enums.VehicleType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class ParkingTicketTest {

    @Test
    void shouldCompleteTicketSuccessfully(){

        //Arrange
        Vehicle vehicle = new Vehicle("AP05AB1234", VehicleType.CAR);

        ParkingSpot spot = new ParkingSpot(1, SpotType.COMPACT);

        ParkingTicket ticket = new ParkingTicket("TICKET1", vehicle, spot);

        //Act
        ticket.completeTicket();

        //Assert
        assertEquals(TicketStatus.COMPLETED, ticket.getStatus());
        assertNotNull(ticket.getExitTime());
    }
}
