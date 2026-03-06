package com.carrentals.controllers;

import com.carrentals.entities.Car;
import com.carrentals.services.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    /**
     * GET /api/cars - Retrieve all cars
     *
     * @return 200 OK with list of cars
     */
    @GetMapping
    public ResponseEntity<List<Car>> getCars() {
        List<Car> cars = carService.getCars();
        return ResponseEntity.ok(cars);
    }

    /**
     * GET /api/cars/{id} - Retrieve a specific car by ID
     *
     * @param id The car ID
     * @return 200 OK with the car, or 404 if not found
     */
    @GetMapping("/{id}")
    public ResponseEntity<Car> getCar(@PathVariable Long id) {
        return carService.getCar(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * POST /api/cars/{id}/rent - Rent a car
     *
     * @param id The car ID to rent
     * @return 200 OK with the rented car, or 400/404 if error
     */
    @PostMapping("/{id}/rent")
    public ResponseEntity<?> rentCar(@PathVariable Long id) {
        try {
            Car rentedCar = carService.rentCar(id);
            return ResponseEntity.ok(rentedCar);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
