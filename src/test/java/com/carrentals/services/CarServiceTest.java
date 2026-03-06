package com.carrentals.services;

import com.carrentals.entities.Car;
import com.carrentals.repositories.CarRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CarServiceTest {

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarService carService;

    private Car testCar;

    @BeforeEach
    void setUp() {
        testCar = new Car();
        testCar.setId(1L);
        testCar.setPlateNumber("ABC-001");
        testCar.setBrand("Tesla Model 3");
        testCar.setPrice(45.50);
        testCar.setAvailable(true);
    }

    @Test
    void testGetCars_ReturnsAllCars() {
        Car car2 = new Car(2L, "DEF-002", "BMW i4", 60.00, true);
        List<Car> expectedCars = Arrays.asList(testCar, car2);

        when(carRepository.findAll()).thenReturn(expectedCars);

        List<Car> result = carService.getCars();

        assertEquals(2, result.size());
        assertEquals("ABC-001", result.get(0).getPlateNumber());
        verify(carRepository, times(1)).findAll();
    }

    @Test
    void testGetCar_WithValidId_ReturnsCar() {
        when(carRepository.findById(1L)).thenReturn(Optional.of(testCar));

        Optional<Car> result = carService.getCar(1L);

        assertTrue(result.isPresent());
        assertEquals("Tesla Model 3", result.get().getBrand());
        verify(carRepository, times(1)).findById(1L);
    }

    @Test
    void testGetCar_WithInvalidId_ReturnsEmpty() {
        when(carRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Car> result = carService.getCar(999L);

        assertFalse(result.isPresent());
        verify(carRepository, times(1)).findById(999L);
    }

    @Test
    void testRentCar_WithAvailableCar_MarkAsUnavailable() {
        when(carRepository.findById(1L)).thenReturn(Optional.of(testCar));
        when(carRepository.save(testCar)).thenReturn(testCar);

        Car result = carService.rentCar(1L);

        assertFalse(result.getAvailable());
        verify(carRepository, times(1)).findById(1L);
        verify(carRepository, times(1)).save(testCar);
    }

    @Test
    void testRentCar_WithUnavailableCar_ThrowsException() {
        testCar.setAvailable(false);
        when(carRepository.findById(1L)).thenReturn(Optional.of(testCar));

        assertThrows(IllegalArgumentException.class, () -> carService.rentCar(1L));
        verify(carRepository, times(1)).findById(1L);
    }

    @Test
    void testRentCar_WithNonExistentCar_ThrowsException() {
        when(carRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> carService.rentCar(999L));
        verify(carRepository, times(1)).findById(999L);
    }
}
