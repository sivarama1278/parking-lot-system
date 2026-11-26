package com.parkinglot.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingLot {

      private String parkingLotId;
      private String name;
      private String address;
      private List<ParkingFloor> floors;

      public ParkingLot(String parkingLotId, String name, String address){

                   this.parkingLotId = parkingLotId;
                   this.name = name;
                   this.address = address;
                   this.floors = new ArrayList<>();
      }

      public void addFloor(ParkingFloor floor){

               if(floor == null){
                    return;
               }

               if(findFloor(floor.getFloorNumber()) != null){
                    return;
               }

               floors.add(floor);
      }

      public ParkingFloor findFloor(int floorNumber){

              for(ParkingFloor floor : floors){

                     if(floor.getFloorNumber() == floorNumber){
                            return floor;
                     }

              }

              return null;

      }

      public int getTotalFloors(){
          return floors.size();
      }

      public int getTotalAvailableSpots(){

          int count = 0;

          for(ParkingFloor floor : floors){
               count = count + floor.getAvailableSpotCount();
          }

          return count;
      }

     public String getParkingLotId(){
          return parkingLotId;
     }

     public String getName(){
          return name;
     }

     public String getAddress(){
          return address;
     }

     public List<ParkingFloor> getFloors(){
          return Collections.unmodifiableList(floors);
     }
}
