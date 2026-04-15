package com.airtribe.ridewise.model;

public class Driver {
    private String id;
    private String name;
    private VehicleType vehicleType;
    private double currentLocationX;
    private double currentLocationY;
    private boolean available;
    private int completedTrips;

    public Driver(String id, String name, VehicleType vehicleType, double x, double y) {
        this.id = id;
        this.name = name;
        this.vehicleType = vehicleType;
        this.currentLocationX = x;
        this.currentLocationY = y;
        this.available = true;
        this.completedTrips = 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public VehicleType getVehicleType() { return vehicleType; }
    public double getCurrentLocationX() { return currentLocationX; }
    public double getCurrentLocationY() { return currentLocationY; }
    public boolean isAvailable() { return available; }
    public int getCompletedTrips() { return completedTrips; }

    public void setAvailable(boolean available) { this.available = available; }
    public void setCurrentLocation(double x, double y) {
        this.currentLocationX = x;
        this.currentLocationY = y;
    }
    public void incrementCompletedTrips() {
        this.completedTrips++;
    }
}
