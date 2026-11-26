package com.parkinglot.strategies;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.models.Vehicle;

public class PricingStrategyFactory implements PricingStrategyProvider{

       @Override
      public PricingStrategy getStrategy(Vehicle vehicle){

            if(vehicle.getVehicleType() == VehicleType.CAR){
                  return new CarPricingStrategy();
            }

            if(vehicle.getVehicleType() == VehicleType.MOTORCYCLE){
                 return new MotorcyclePricingStrategy();
            }

            if(vehicle.getVehicleType() == VehicleType.TRUCK){
                 return new TruckPricingStrategy();
            }

            throw new IllegalArgumentException("Unsupported vehicle type");
      }
}
