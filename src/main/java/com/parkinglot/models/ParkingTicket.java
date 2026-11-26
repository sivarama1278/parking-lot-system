package com.parkinglot.models;

import java.time.LocalDateTime;
import java.time.Duration;
import com.parkinglot.enums.TicketStatus;

public class ParkingTicket {

          private String ticketId;
          private Vehicle vehicle;
          private ParkingSpot parkingSpot;
          private LocalDateTime entryTime;
          private LocalDateTime exitTime;
          private TicketStatus status;

    public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot) {

        this.ticketId = ticketId;
        this.vehicle = vehicle;
        this.parkingSpot = parkingSpot;
        this.entryTime = LocalDateTime.now();
        this.exitTime = null;
        this.status = TicketStatus.ACTIVE;
    }

          public ParkingTicket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot, LocalDateTime entryTime, LocalDateTime exitTime){

                      this.ticketId = ticketId;
                      this.vehicle = vehicle;
                      this.parkingSpot = parkingSpot;
                      this.entryTime = entryTime;
                      this.exitTime = exitTime;
                      this.status = TicketStatus.COMPLETED;
          }

          public void completeTicket(){

              if(status == TicketStatus.COMPLETED){
                    return;
              }

              this.exitTime = LocalDateTime.now();
              this.status = TicketStatus.COMPLETED;
          }

         public Duration getParkingDuration(){

                if(exitTime == null){
                      return Duration.between(entryTime, LocalDateTime.now());
                }

                return Duration.between(entryTime, exitTime);
         }

         public boolean isActive(){
              return status == TicketStatus.ACTIVE;
         }

         public boolean isCompleted(){
              return status == TicketStatus.COMPLETED;
         }

         public String getTicketId(){
              return ticketId;
         }

         public Vehicle getVehicle(){
              return vehicle;
         }

         public ParkingSpot getParkingSpot(){
              return parkingSpot;
         }

         public LocalDateTime getEntryTime(){
              return entryTime;
         }

         public LocalDateTime getExitTime(){
              return exitTime;
         }

         public TicketStatus getStatus(){
              return status;
         }
}
