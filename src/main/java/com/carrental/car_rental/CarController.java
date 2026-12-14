package com.carrental.car_rental;

import org.springframework.web.bind.annotation.*;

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
    public long countCars() {
        return carService.countCars();
    }

    @GetMapping("/cars/{id}")
    public Car getCar(@PathVariable Long id) {
        return carService.getCar(id);
    }

    @PostMapping("/cars")
    public Car addCar(@RequestBody Car car) {
        return carService.addCar(car);
    }

    @DeleteMapping("/cars/{id}")
    public void deleteCar(@PathVariable Long id) {
        carService.deleteCar(id);
    }

    @PostMapping("/cars/setprice/{id}")
    public Car setPrice(@PathVariable Long id, @RequestParam int price) {
        return carService.setPrice(id, price);
    }
}