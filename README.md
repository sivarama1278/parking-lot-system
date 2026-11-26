# Parking Lot Management System

A Java-based Parking Lot Management System built using Object-Oriented Programming and Low-Level Design (LLD) principles.

## Features

- Manage parking lots, floors, and parking spots.
- Support motorcycles, cars, and trucks.
- Allocate suitable available parking spots based on vehicle type.
- Generate parking tickets when vehicles enter.
- Complete tickets when vehicles exit.
- Calculate parking fees based on parking duration and vehicle type.
- Handle unavailable parking spots and invalid tickets using custom exceptions.

## Technology Stack

- Java 24
- Maven
- JUnit 5

## Design Patterns

- **Strategy Pattern:** Separate pricing strategies for motorcycles, cars, and trucks.
- **Factory Pattern:** Select the appropriate pricing strategy based on vehicle type.
- **Dependency Injection:** Inject the pricing strategy provider into ParkingService through its constructor.

## SOLID Principles

The project demonstrates:

- Single Responsibility Principle (SRP)
- Open/Closed Principle (OCP)
- Liskov Substitution Principle (LSP)
- Interface Segregation Principle (ISP)
- Dependency Inversion Principle (DIP)

## Project Structure

```text
src
├── main
│   └── java
│       └── com.parkinglot
│           ├── enums
│           ├── exceptions
│           ├── models
│           ├── services
│           ├── strategies
│           └── Main.java
└── test
    └── java
        └── com.parkinglot
            ├── models
            ├── services
            └── strategies
```

## Run the Application

Compile the project:

```bash
mvn clean compile
```

Run unit tests:

```bash
mvn clean test
```

Run the application using the `Main` class in IntelliJ IDEA.

## Unit Testing

The project includes 8 JUnit 5 test cases covering:

- Parking and removing vehicles.
- Available parking spot counting.
- Ticket completion.
- Total available spots across floors.
- Parking and unparking workflows.
- Rejection when no suitable spot is available.
- Parking fee calculation and hourly rounding.

## Future Enhancements

- REST APIs using Spring Boot.
- Database integration using Spring Data JPA.
- Concurrent parking allocation.
- Persistent ticket management.