# Car Rental

A car rental system built with Java and Spring Boot.

## Tech stack
- Java 21
- Spring Boot
- Maven

## What works so far
- `GET /cars` - list of all cars
- `GET /cars/{index}` - car by index (returns 404 if it does not exist)
- `GET /cars/count` - number of cars
- `GET /cars/first` and `GET /cars/last` - first and last car

## How to run
1. Clone the repository.
2. Run the main class in IntelliJ.
3. Open `http://localhost:8080/cars` in your browser.

## Planned features
- adding cars (POST)
- PostgreSQL database
- car reservations