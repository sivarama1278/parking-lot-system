package com.parkinglot;

import com.parkinglot.models.ParkingSpot;
import com.parkinglot.models.ParkingFloor;
import com.parkinglot.models.ParkingLot;
import com.parkinglot.models.Vehicle;
import com.parkinglot.models.ParkingTicket;

import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;

import com.parkinglot.services.ParkingService;

import com.parkinglot.strategies.PricingStrategyFactory;

public class Main {

    public static void main(String[] args){

          //Create Parking lot
        ParkingLot parkingLot = new ParkingLot("PL1", "City Parking", "Hyderabad");

        //Create Parking floor
        ParkingFloor floor = new ParkingFloor(1);

        //Create Parking Spots
        ParkingSpot spot1 = new ParkingSpot(1, SpotType.MOTORCYCLE);
        ParkingSpot spot2 = new ParkingSpot(2, SpotType.COMPACT);
        ParkingSpot spot3 = new ParkingSpot(3, SpotType.LARGE);

        //Add spots to floor
        floor.addParkingSpot(spot1);
        floor.addParkingSpot(spot2);
        floor.addParkingSpot(spot3);

        //Add floor to parking lot
        parkingLot.addFloor(floor);

        PricingStrategyFactory pricingStrategyFactory = new PricingStrategyFactory();
        ParkingService parkingService = new ParkingService(parkingLot, pricingStrategyFactory);

        //Create a vehicle
        Vehicle vehicle = new Vehicle("AP05AB1234", VehicleType.CAR);

        //Park the vehicle
        ParkingTicket ticket = parkingService.parkVehicle(vehicle);

        System.out.println("----PARKING DETAILS----------");
        System.out.println("Ticket ID: " + ticket.getTicketId());
        System.out.println("Ticket Status: " + ticket.getStatus());
        System.out.println("Allocated spot: " + ticket.getParkingSpot().getSpotNumber());
        System.out.println("Spot status: " + spot2.getStatus());

        //Unpark the vehicle
        ParkingTicket completedTicket = parkingService.unparkVehicle(ticket.getTicketId());


        System.out.println("\n-----EXIT DETAILS------");
        System.out.println("Ticket Id: " + completedTicket.getTicketId());
        System.out.println("Exit time: " + completedTicket.getExitTime());
        System.out.println("Final Ticket Status: " + completedTicket.getStatus());
        System.out.println("Spot Status: " + spot2.getStatus());

        double parkingFee = parkingService.calculateParkingFee(completedTicket);

        System.out.println("Parking fee: " + parkingFee);
        System.out.println("Spot Status: " +spot2.getStatus());
    }
}
