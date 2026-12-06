package com.carrental.car_rental;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class CarController {
    private final List<Car> cars = List.of(
            new Car("Toyota", "Corolla", 100),
            new Car("Volkswagen", "Passat b5", 80),
            new Car("Porsche", "Panamera", 200)
    );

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
        return cars.getFirst();
    }

    @GetMapping("/cars/last")
    public Car getLastCar() {
        return cars.getLast();
    }

    @GetMapping("/cars/{index}")
    public Car getCarByIndex(@PathVariable int index) {
        if (index < 0 || index >= cars.size()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nie ma takiego auta");
        }
        return cars.get(index);
    }
}
