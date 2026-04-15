package com.airtribe.ridewise;

import com.airtribe.ridewise.exception.NoDriverAvailableException;
import com.airtribe.ridewise.model.Driver;
import com.airtribe.ridewise.model.Ride;
import com.airtribe.ridewise.model.Rider;
import com.airtribe.ridewise.model.VehicleType;
import com.airtribe.ridewise.service.DriverService;
import com.airtribe.ridewise.service.RideService;
import com.airtribe.ridewise.service.RiderService;
import com.airtribe.ridewise.strategy.DefaultFareStrategy;
import com.airtribe.ridewise.strategy.LeastActiveDriverStrategy;
import com.airtribe.ridewise.strategy.NearestDriverStrategy;
import com.airtribe.ridewise.strategy.PeakHourFareStrategy;
import com.airtribe.ridewise.util.IdGenerator;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RiderService riderService = new RiderService();
        DriverService driverService = new DriverService();
        RideService rideService = new RideService(driverService, new NearestDriverStrategy(), new DefaultFareStrategy());

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Welcome to RideWise System");

        while (running) {
            System.out.println("\nOptions:");
            System.out.println("1. Add Rider");
            System.out.println("2. Add Driver");
            System.out.println("3. View Available Drivers");
            System.out.println("4. Request Ride");
            System.out.println("5. Complete Ride");
            System.out.println("6. View Rides");
            System.out.println("7. Exit");
            System.out.print("Select an option: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        addRider(scanner, riderService);
                        break;
                    case 2:
                        addDriver(scanner, driverService);
                        break;
                    case 3:
                        viewAvailableDrivers(driverService);
                        break;
                    case 4:
                        requestRide(scanner, riderService, rideService);
                        break;
                    case 5:
                        completeRide(scanner, rideService);
                        break;
                    case 6:
                        viewRides(rideService);
                        break;
                    case 7:
                        running = false;
                        System.out.println("Exiting RideWise. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void addRider(Scanner scanner, RiderService riderService) {
        System.out.print("Enter rider name: ");
        String name = scanner.nextLine();
        System.out.print("Enter location X: ");
        double x = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter location Y: ");
        double y = Double.parseDouble(scanner.nextLine());

        Rider rider = new Rider(IdGenerator.generateId(), name, x, y);
        riderService.registerRider(rider);
        System.out.println("Rider added successfully! ID: " + rider.getId());
    }

    private static void addDriver(Scanner scanner, DriverService driverService) {
        System.out.print("Enter driver name: ");
        String name = scanner.nextLine();
        System.out.print("Enter vehicle type (BIKE, AUTO, CAR): ");
        VehicleType type = VehicleType.valueOf(scanner.nextLine().toUpperCase());
        System.out.print("Enter location X: ");
        double x = Double.parseDouble(scanner.nextLine());
        System.out.print("Enter location Y: ");
        double y = Double.parseDouble(scanner.nextLine());

        Driver driver = new Driver(IdGenerator.generateId(), name, type, x, y);
        driverService.registerDriver(driver);
        System.out.println("Driver added successfully! ID: " + driver.getId());
    }

    private static void viewAvailableDrivers(DriverService driverService) {
        List<Driver> drivers = driverService.getAvailableDrivers();
        if (drivers.isEmpty()) {
            System.out.println("No available drivers.");
        } else {
            System.out.println("Available Drivers:");
            for (Driver driver : drivers) {
                System.out.printf("ID: %s, Name: %s, Vehicle: %s, Location: (%.2f, %.2f), Trips: %d\n",
                        driver.getId(), driver.getName(), driver.getVehicleType(),
                        driver.getCurrentLocationX(), driver.getCurrentLocationY(), driver.getCompletedTrips());
            }
        }
    }

    private static void requestRide(Scanner scanner, RiderService riderService, RideService rideService) {
        System.out.print("Enter rider ID: ");
        String riderId = scanner.nextLine();
        Rider rider = riderService.getRiderById(riderId).orElse(null);
        
        if (rider == null) {
            System.out.println("Rider not found.");
            return;
        }

        System.out.print("Enter estimated ride distance (in km): ");
        double distance = Double.parseDouble(scanner.nextLine());

        System.out.println("Select Ride Matching Strategy (1: Nearest, 2: Least Active): ");
        int matchChoice = Integer.parseInt(scanner.nextLine());
        if (matchChoice == 2) {
            rideService.setMatchingStrategy(new LeastActiveDriverStrategy());
        } else {
            rideService.setMatchingStrategy(new NearestDriverStrategy());
        }

        System.out.println("Select Fare Strategy (1: Default, 2: Peak Hour): ");
        int fareChoice = Integer.parseInt(scanner.nextLine());
        if (fareChoice == 2) {
            rideService.setFareStrategy(new PeakHourFareStrategy());
        } else {
            rideService.setFareStrategy(new DefaultFareStrategy());
        }

        Ride ride = rideService.requestRide(rider, distance);
        System.out.println("Ride requested! ID: " + ride.getId());

        try {
            rideService.assignDriver(ride);
            System.out.println("Driver assigned successfully!");
            System.out.println("Assigned Driver ID: " + ride.getDriver().getId() + " - Name: " + ride.getDriver().getName());
        } catch (NoDriverAvailableException e) {
            System.out.println("Failed to assign driver: " + e.getMessage());
        }
    }

    private static void completeRide(Scanner scanner, RideService rideService) {
        System.out.print("Enter ride ID to complete: ");
        String rideId = scanner.nextLine();

        try {
            rideService.completeRide(rideId);
            System.out.println("Ride completed successfully!");
            Optional<Ride> rideOpt = rideService.getAllRides().stream().filter(r -> r.getId().equals(rideId)).findFirst();
            rideOpt.ifPresent(ride -> System.out.println("Fare Receipt: " + ride.getFareReceipt()));
        } catch (Exception e) {
            System.out.println("Error completing ride: " + e.getMessage());
        }
    }

    private static void viewRides(RideService rideService) {
        List<Ride> rides = rideService.getAllRides();
        if (rides.isEmpty()) {
            System.out.println("No rides found.");
        } else {
            System.out.println("All Rides:");
            for (Ride ride : rides) {
                System.out.printf("Ride ID: %s, Status: %s, Driver: %s, Rider: %s\n",
                        ride.getId(), ride.getStatus(),
                        (ride.getDriver() != null ? ride.getDriver().getName() : "None"),
                        ride.getRider().getName());
            }
        }
    }
}
