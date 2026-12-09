package com.carrental.car_rental;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CarRepository {
    private final List<Car> cars = new ArrayList<>(List.of(
            new Car("Toyota", "Corolla", 100),
            new Car("Volkswagen", "Passat b5", 80),
            new Car("Porsche", "Panamera", 200)
    ));

    public List<Car> findAll() {
        return cars;
    }

    public void save(Car car) {
        cars.add(car);
    }

    public Car removeLast() {
        return cars.removeLast();
    }
}
