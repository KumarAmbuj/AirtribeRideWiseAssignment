package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Ride;

public class PeakHourFareStrategy implements FareStrategy {
    private static final double RATE_PER_KM = 15.0;
    private static final double BASE_FARE = 60.0;
    private static final double SURCHARGE_MULTIPLIER = 1.2;

    @Override
    public double calculateFare(Ride ride) {
        return (BASE_FARE + (ride.getDistance() * RATE_PER_KM)) * SURCHARGE_MULTIPLIER;
    }
}
