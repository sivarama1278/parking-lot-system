package com.parkinglot.models;

import com.parkinglot.enums.SpotStatus;
import com.parkinglot.enums.SpotType;

public class ParkingSpot {

       private int spotNumber;
       private SpotType spotType;
       private SpotStatus status;
       private Vehicle vehicle;

       public ParkingSpot(int spotNumber, SpotType spotType){

            this.spotNumber = spotNumber;
            this.spotType = spotType;
            this.status = SpotStatus.AVAILABLE;
            this.vehicle = null;
       }

       public boolean parkVehicle(Vehicle vehicle){

             if(status == SpotStatus.OCCUPIED || vehicle == null){
                    return false;
             }

             this.vehicle = vehicle;
             this.status = SpotStatus.OCCUPIED;

             return true;
       }

       public Vehicle removeVehicle(){

             if(status == SpotStatus.AVAILABLE){
                  return null;
             }

             Vehicle parkedVehicle = this.vehicle;

             this.vehicle = null;
             this.status = SpotStatus.AVAILABLE;

             return parkedVehicle;
       }

       public int getSpotNumber(){
           return spotNumber;
       }

       public SpotType getSpotType(){
           return spotType;
       }

       public SpotStatus getStatus(){
            return status;
       }

       public Vehicle getVehicle(){
           return vehicle;
       }
}
