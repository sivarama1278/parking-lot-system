package com.parkinglot.models;

import com.parkinglot.enums.SpotStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingFloor {

    private int floorNumber;
    private List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber){

        this.floorNumber = floorNumber;
        this.parkingSpots = new ArrayList<>();
    }

    public void addParkingSpot(ParkingSpot parkingSpot){

        if(parkingSpot != null){
              parkingSpots.add(parkingSpot);
        }
    }

    public ParkingSpot findParkingSpot(int spotNumber){

             for(ParkingSpot spot : parkingSpots){

                  if(spot.getSpotNumber() == spotNumber){
                        return spot;
                  }
             }

             return null;
    }

    public int getAvailableSpotCount(){

        int count = 0;

        for(ParkingSpot spot : parkingSpots){

            if(spot.getStatus() == SpotStatus.AVAILABLE){
                   count++;
            }
        }

        return count;
    }

    public int getFloorNumber(){
         return floorNumber;
    }

    public List<ParkingSpot> getParkingSpots(){
          return Collections.unmodifiableList(parkingSpots);
    }
}
