package com.carrental.car_rental;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CarService {
    private final CarRepository carRepository;

    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public List<Car> getAll() {
        return carRepository.findAll();
    }

    public Car getFirst() {
        List<Car> cars = carRepository.findAll();
        if (cars.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brak aut");
        return cars.get(0);
    }

    public Car getLast() {
        List<Car> cars = carRepository.findAll();
        if (cars.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Brak aut");
        return cars.getLast();
    }

    public int countCars() {
        List<Car> cars = carRepository.findAll();
        return cars.size();
    }

    public Car getCar(int index) {
        List<Car> cars = carRepository.findAll();
        if (index >= cars.size() || index < 0)
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nieprawidłowy index");
        return cars.get(index);
    }

    public Car addCar(Car car) {
        if (car.getBrand() == null || car.getBrand().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nieprawidłowa marka");
        if (car.getModel() == null || car.getModel().isBlank())
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nieprawidłowy model");
        if (car.getPricePerDay() <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Nieprawidłowa cena");
        carRepository.save(car);
        return car;
    }

    public Car removeLast() {
        List<Car> cars = carRepository.findAll();

        if (cars.isEmpty())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Pusta lista");
        return carRepository.removeLast();
    }

    public Car setPrice(int index, int price) {
        List<Car> cars = carRepository.findAll();

        if (index < 0 || index >= cars.size())
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Błędny index");
        if (price <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Błędna cena");

        carRepository.setPrice(index, price);
        return cars.get(index);
    }
}
