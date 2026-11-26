package com.parkinglot.services;

import com.parkinglot.exceptions.InvalidParkingTicketException;
import com.parkinglot.exceptions.ParkingSpotNotAvailableException;
import com.parkinglot.models.ParkingFloor;
import com.parkinglot.models.ParkingTicket;
import com.parkinglot.models.ParkingLot;
import com.parkinglot.models.Vehicle;
import com.parkinglot.models.ParkingSpot;
import com.parkinglot.enums.SpotStatus;
import com.parkinglot.enums.SpotType;
import com.parkinglot.enums.VehicleType;
import com.parkinglot.strategies.PricingStrategy;
import com.parkinglot.strategies.PricingStrategyFactory;
import com.parkinglot.strategies.PricingStrategyProvider;


import java.util.HashMap;
import java.util.Map;

public class ParkingService {

   private ParkingLot parkingLot;
   private Map<String, ParkingTicket> tickets;
   private int nextTicketNumber;
   private PricingStrategyProvider pricingStrategyProvider;

   public ParkingService(ParkingLot parkingLot, PricingStrategyProvider pricingStrategyProvider){

       this.parkingLot = parkingLot;
       this.pricingStrategyProvider = pricingStrategyProvider;
       this.tickets = new HashMap<>();
       this.nextTicketNumber = 1;
   }

   private boolean canParkVehicleInSpot(Vehicle vehicle, ParkingSpot spot){

               if(vehicle.getVehicleType() == VehicleType.MOTORCYCLE &&
                    spot.getSpotType() == SpotType.MOTORCYCLE){
                      return true;
               }

               if(vehicle.getVehicleType() == VehicleType.CAR &&
                       (spot.getSpotType() == SpotType.COMPACT ||
                               spot.getSpotType() == SpotType.LARGE)){
                       return true;
               }

               if(vehicle.getVehicleType() == VehicleType.TRUCK &&
                    spot.getSpotType() == SpotType.LARGE){
                     return true;
               }

               return false;
   }

   private ParkingSpot findAvailableSpot(Vehicle vehicle){

         for(ParkingFloor floor : parkingLot.getFloors()){

             for(ParkingSpot spot : floor.getParkingSpots()){

                      if(spot.getStatus() == SpotStatus.AVAILABLE &&
                              canParkVehicleInSpot(vehicle, spot)){

                               return spot;
                 }

             }
         }

         return null;
   }

   private String generateTicketId(){

       String ticketId = "TICKET" + nextTicketNumber;

       nextTicketNumber++;

       return ticketId;
   }

   public ParkingTicket parkVehicle(Vehicle vehicle){

       if(vehicle == null){
             throw new IllegalArgumentException("Vehicle cannot be null");
       }

       ParkingSpot spot = findAvailableSpot(vehicle);

       if(spot == null){
            throw new ParkingSpotNotAvailableException("No Suitable parking spot available");
       }

       boolean parked = spot.parkVehicle(vehicle);

       if(!parked){
           throw new ParkingSpotNotAvailableException("Unable to park vehicle in the selected spot");
       }

       String ticketId = generateTicketId();

       ParkingTicket ticket = new ParkingTicket(ticketId, vehicle, spot);

       tickets.put(ticketId, ticket);

       return ticket;
   }

   public ParkingTicket unparkVehicle(String ticketId){

       ParkingTicket ticket = tickets.get(ticketId);

       if(ticket == null){
            throw new InvalidParkingTicketException("Invalid parking ticket: " + ticketId);
       }

       if(ticket.isCompleted()){
          throw new InvalidParkingTicketException("Parking ticket is already completed");
       }

       ParkingSpot spot = ticket.getParkingSpot();

       Vehicle vehicle = spot.removeVehicle();

       if(vehicle == null){
              throw new IllegalArgumentException("No vehicle found in the parking spot");
       }

       ticket.completeTicket();

       return ticket;
   }



   public double calculateParkingFee(ParkingTicket ticket){

             if(ticket == null){
                  throw new IllegalArgumentException("Ticket cannot be null");
             }

             if(!ticket.isCompleted()){
                  throw new IllegalArgumentException("Cannot calculate fee before ticket is completed");
             }

             PricingStrategy strategy = pricingStrategyProvider.getStrategy(ticket.getVehicle());

             return strategy.calculateFee(ticket);
   }
}
