package com.carrentals.services;

import com.carrentals.entities.Car;
import com.carrentals.repositories.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CarService {

    private final CarRepository carRepository;

    /**
     * Retrieves all cars in the rental system
     *
     * @return List of all cars
     */
    public List<Car> getCars() {
        return carRepository.findAll();
    }

    /**
     * Retrieves a specific car by its ID
     *
     * @param id The ID of the car
     * @return Optional containing the car if found
     */
    public Optional<Car> getCar(Long id) {
        return carRepository.findById(id);
    }

    /**
     * Rents a car (marks it as unavailable)
     *
     * @param id The ID of the car to rent
     * @return The rented car if successful
     * @throws IllegalArgumentException if car is not found or already rented
     */
    public Car rentCar(Long id) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Car with ID " + id + " not found"));

        if (!car.getAvailable()) {
            throw new IllegalArgumentException("Car with ID " + id + " is not available for rent");
        }

        car.setAvailable(false);
        return carRepository.save(car);
    }
}
