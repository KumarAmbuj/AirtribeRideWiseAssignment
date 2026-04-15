package com.airtribe.ridewise.model;

public class Rider {
    private String id;
    private String name;
    private double locationX;
    private double locationY;

    public Rider(String id, String name, double locationX, double locationY) {
        this.id = id;
        this.name = name;
        this.locationX = locationX;
        this.locationY = locationY;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getLocationX() { return locationX; }
    public double getLocationY() { return locationY; }
    
    public void setLocation(double x, double y) {
        this.locationX = x;
        this.locationY = y;
    }
}
