package com.carrental.car_rental;

import org.springframework.http.HttpStatus;
import org.springframework.web.HttpMediaTypeException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class CarController {
    private final List<Car> cars = new ArrayList<>(List.of(
            new Car("Toyota", "Corolla", 100),
            new Car("Volkswagen", "Passat b5", 80),
            new Car("Porsche", "Panamera", 200)
    ));

    @PostMapping("/cars")
    public Car addCar(@RequestBody Car car) {
        cars.add(car);
        return car;
    }

    @PostMapping("/cars/removelast")
    public Car removeLast() {
        if (cars.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brak aut na liście");
        }
        return cars.removeLast();
    }

    @PostMapping("/cars/{index}/price")
    public Car changePrice(@PathVariable int index, @RequestParam int price) {
        if (index < 0 || index >= cars.size())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie ma auta o takim indeksie");
        if (price < 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cena nie może być ujemna");
        Car car = cars.get(index);
        car.setPricePerDay(price);
        return car;
    }

    @PostMapping("/cars/discount")
    public List<Car> carsDiscount(@RequestParam int discount) {
        if (discount < 0 || discount > 100)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nieprawidłowa zniżka");
        if (cars.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brak aut");

        int oldPrice, newPrice;
        for (int i = 0; i < cars.size(); i++) {
            oldPrice = cars.get(i).getPricePerDay();
            newPrice = oldPrice * (100 - discount) / 100;
            cars.get(i).setPricePerDay(newPrice);
        }
        return cars;
    }

    @GetMapping("/cars")
    public List<Car> getCars() {
        return cars;
    }

    @GetMapping("/cars/count")
    public int getCarCount() {
        return cars.size();
    }

    @GetMapping("/cars/first")
    public Car getFirstCar() {
        if (cars.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brak aut na liście");
        }
        return cars.getFirst();
    }

    @GetMapping("/cars/last")
    public Car getLastCar() {
        if (cars.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brak aut na liście");
        }
        return cars.getLast();
    }

    @GetMapping("/cars/{index}")
    public Car getCarByIndex(@PathVariable int index) {
        if (index < 0 || index >= cars.size()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie ma takiego auta");
        }
        return cars.get(index);
    }
}
