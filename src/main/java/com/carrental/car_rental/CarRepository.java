package com.carrental.car_rental;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarRepository extends JpaRepository<Car, Long> {
    Optional<Car> findFirstByOrderByIdAsc();
    Optional<Car> findFirstByOrderByIdDesc();

}
