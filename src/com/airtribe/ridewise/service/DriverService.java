package com.airtribe.ridewise.service;

import com.airtribe.ridewise.model.Driver;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DriverService {
    private final List<Driver> drivers = new ArrayList<>();

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void updateAvailability(String driverId, boolean available) {
        drivers.stream()
                .filter(d -> d.getId().equals(driverId))
                .findFirst()
                .ifPresent(driver -> driver.setAvailable(available));
    }

    public List<Driver> getAvailableDrivers() {
        return drivers.stream()
                .filter(Driver::isAvailable)
                .collect(Collectors.toList());
    }
    
    public List<Driver> getAllDrivers() {
        return drivers;
    }
}
