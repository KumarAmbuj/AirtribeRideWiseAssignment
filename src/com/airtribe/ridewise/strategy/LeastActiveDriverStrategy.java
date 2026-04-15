package com.airtribe.ridewise.strategy;

import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Rider;
import java.util.List;

public class LeastActiveDriverStrategy implements RideMatchingStrategy {
    @Override
    public Driver findDriver(Rider rider, List<Driver> drivers) {
        Driver leastActiveDriver = null;
        int minTrips = Integer.MAX_VALUE;

        for (Driver driver : drivers) {
            if (driver.getCompletedTrips() < minTrips) {
                minTrips = driver.getCompletedTrips();
                leastActiveDriver = driver;
            }
        }
        return leastActiveDriver;
    }
}
