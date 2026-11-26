package com.parkinglot.exceptions;

public class ParkingSpotNotAvailableException extends RuntimeException{

     public ParkingSpotNotAvailableException(String message){
         super(message);
     }
}
