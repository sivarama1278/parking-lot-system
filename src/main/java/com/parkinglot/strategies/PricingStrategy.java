package com.parkinglot.strategies;

import com.parkinglot.models.ParkingTicket;

public interface PricingStrategy {

    double calculateFee(ParkingTicket ticket);
}
