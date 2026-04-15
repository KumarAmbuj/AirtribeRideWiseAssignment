package com.airtribe.ridewise.service;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.FareReceipt;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.RideStatus;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.strategy.FareStrategy;
import com.airtribe.ridewise.strategy.RideMatchingStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RideService {
    private RideMatchingStrategy matchingStrategy;
    private FareStrategy fareStrategy;
    private final DriverService driverService;
    private final List<Ride> rides = new ArrayList<>();

    public RideService(DriverService driverService, RideMatchingStrategy matchingStrategy, FareStrategy fareStrategy) {
        this.driverService = driverService;
        this.matchingStrategy = matchingStrategy;
        this.fareStrategy = fareStrategy;
    }
    
    public void setMatchingStrategy(RideMatchingStrategy matchingStrategy) {
        this.matchingStrategy = matchingStrategy;
    }

    public void setFareStrategy(FareStrategy fareStrategy) {
        this.fareStrategy = fareStrategy;
    }

    public Ride requestRide(Rider rider, double distance) {
        Ride ride = new Ride(IdGenerator.generateId(), rider, distance);
        rides.add(ride);
        return ride;
    }

    public void assignDriver(Ride ride) {
        List<Driver> availableDrivers = driverService.getAvailableDrivers();
        if (availableDrivers.isEmpty()) {
            ride.setStatus(RideStatus.CANCELLED);
            throw new NoDriverAvailableException("No drivers are currently available.");
        }

        Driver matchedDriver = matchingStrategy.findDriver(ride.getRider(), availableDrivers);
        if (matchedDriver == null) {
            ride.setStatus(RideStatus.CANCELLED);
            throw new NoDriverAvailableException("Unable to find a suitable driver.");
        }

        ride.setDriver(matchedDriver);
        ride.setStatus(RideStatus.ASSIGNED);
        matchedDriver.setAvailable(false);
    }

    public FareReceipt calculateFare(Ride ride) {
        double amount = fareStrategy.calculateFare(ride);
        return new FareReceipt(ride.getId(), amount);
    }

    public void completeRide(String rideId) {
        Optional<Ride> optionalRide = rides.stream()
                .filter(r -> r.getId().equals(rideId))
                .findFirst();

        if (optionalRide.isPresent()) {
            Ride ride = optionalRide.get();
            if (ride.getStatus() == RideStatus.ASSIGNED) {
                ride.setStatus(RideStatus.COMPLETED);
                if (ride.getDriver() != null) {
                    ride.getDriver().setAvailable(true);
                    ride.getDriver().incrementCompletedTrips();
                }
                FareReceipt receipt = calculateFare(ride);
                ride.setFareReceipt(receipt);
            } else {
                throw new IllegalStateException("Ride is not in ASSIGNED state.");
            }
        } else {
            throw new IllegalArgumentException("Ride not found with ID: " + rideId);
        }
    }
    
    public List<Ride> getAllRides() {
        return rides;
    }
}
