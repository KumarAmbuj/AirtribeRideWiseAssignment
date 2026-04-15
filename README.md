# RideWise System

RideWise is a simplified, console-based Ride-Sharing System built in Java to demonstrate Low-Level Design (LLD), Object-Oriented Programming (OOP) concepts, and SOLID principles.

## Architecture Highlights
- **Composition over Inheritance:** Services coordinate responsibilities without hard-coded super classes.
- **Strategy Pattern:** Pricing formats and Ride allocators can be plugged in completely symmetrically.
- **Law of Demeter & Coupling:** Clear separation utilizing direct method interactions with service dependencies.

## Features
- **Register Riders and Drivers**
- **View Available Drivers**
- **Dynamic Ride Matching** (Nearest driver, Least active driver)
- **Dynamic Fare Calculation** (Standard, Peak hour)
- **Ride Lifecycle Tracking**

## How to Run:
Since this is a console application built with pure Java:
1. Compile the project files:
   ```bash
   javac src/com/airtribe/ridewise/**/*.java src/com/airtribe/ridewise/*.java -d out
   ```
2. Run the Main class:
   ```bash
   java -cp out com.airtribe.ridewise.Main
   ```
