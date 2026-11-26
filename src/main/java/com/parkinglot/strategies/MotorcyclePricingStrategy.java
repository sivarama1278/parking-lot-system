package com.parkinglot.strategies;

import com.parkinglot.models.ParkingTicket;

public class MotorcyclePricingStrategy implements PricingStrategy{

     private static final double HOURLY_RATE = 20.0;

     @Override
    public double calculateFee(ParkingTicket ticket){

           long parkingMinutes = ticket.getParkingDuration().toMinutes();

           long billedHours = (parkingMinutes + 59) / 60;

           if(billedHours < 1){
               billedHours = 1;
           }

           return billedHours * HOURLY_RATE;
     }
}
