package com.carrental.car_rental;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class CarController {
    private final CarService carService;

    public CarController(CarService carService) {
        this.carService = carService;
    }

    @GetMapping("/cars")
    public List<Car> getCars() {
        return carService.getAll();
    }

    @GetMapping("/cars/first")
    public Car getFirst() {
        return carService.getFirst();
    }

    @GetMapping("/cars/last")
    public Car getLast() {
        return carService.getLast();
    }

    @GetMapping("/cars/count")
    public int countCars() {
        return carService.countCars();
    }

    @GetMapping("/cars/{index}")
    public Car getCar(@PathVariable int index) {
        return carService.getCar(index);
    }
}