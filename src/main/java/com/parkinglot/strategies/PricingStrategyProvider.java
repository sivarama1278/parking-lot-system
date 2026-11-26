package com.parkinglot.strategies;

import com.parkinglot.models.Vehicle;

public interface PricingStrategyProvider {

    PricingStrategy getStrategy(Vehicle vehicle);
}
