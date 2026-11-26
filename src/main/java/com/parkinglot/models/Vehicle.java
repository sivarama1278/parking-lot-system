package com.parkinglot.models;

import com.parkinglot.enums.VehicleType;

public class Vehicle {

     private String licensePlate;
     private VehicleType vehicleType;

     public Vehicle(String licensePate, VehicleType vehicleType){

            this.licensePlate = licensePate;
            this.vehicleType = vehicleType;
     }

     public String getLicensePlate(){
         return licensePlate;
     }

     public VehicleType getVehicleType(){
           return vehicleType;
     }
}
