package com.parkinglot.exceptions;

public class InvalidParkingTicketException extends RuntimeException{

     public InvalidParkingTicketException(String message){
         super(message);
     }
}
