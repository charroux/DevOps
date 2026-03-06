package com.carrentals.controllers;

import com.carrentals.entities.Car;
import com.carrentals.services.CarService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CarService carService;

    private Car testCar;

    @BeforeEach
    void setUp() {
        testCar = new Car(1L, "ABC-001", "Tesla Model 3", 45.50, true);
    }

    @Test
    void testGetCars_ReturnsOkWithCars() throws Exception {
        Car car2 = new Car(2L, "DEF-002", "BMW i4", 60.00, true);
        List<Car> cars = Arrays.asList(testCar, car2);

        when(carService.getCars()).thenReturn(cars);

        mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].plateNumber", is("ABC-001")))
                .andExpect(jsonPath("$[1].brand", is("BMW i4")));

        verify(carService, times(1)).getCars();
    }

    @Test
    void testGetCar_WithValidId_ReturnsOkWithCar() throws Exception {
        when(carService.getCar(1L)).thenReturn(Optional.of(testCar));

        mockMvc.perform(get("/api/cars/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.plateNumber", is("ABC-001")))
                .andExpect(jsonPath("$.brand", is("Tesla Model 3")))
                .andExpect(jsonPath("$.price", is(45.50)));

        verify(carService, times(1)).getCar(1L);
    }

    @Test
    void testGetCar_WithInvalidId_ReturnsNotFound() throws Exception {
        when(carService.getCar(999L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/cars/999"))
                .andExpect(status().isNotFound());

        verify(carService, times(1)).getCar(999L);
    }

    @Test
    void testRentCar_WithValidId_ReturnsOkWithRentedCar() throws Exception {
        testCar.setAvailable(false);
        when(carService.rentCar(1L)).thenReturn(testCar);

        mockMvc.perform(post("/api/cars/1/rent"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available", is(false)))
                .andExpect(jsonPath("$.plateNumber", is("ABC-001")));

        verify(carService, times(1)).rentCar(1L);
    }

    @Test
    void testRentCar_WithUnavailableCar_ReturnsBadRequest() throws Exception {
        when(carService.rentCar(1L))
                .thenThrow(new IllegalArgumentException("Car with ID 1 is not available for rent"));

        mockMvc.perform(post("/api/cars/1/rent"))
                .andExpect(status().isBadRequest());

        verify(carService, times(1)).rentCar(1L);
    }

    @Test
    void testRentCar_WithNonExistentCar_ReturnsBadRequest() throws Exception {
        when(carService.rentCar(999L))
                .thenThrow(new IllegalArgumentException("Car with ID 999 not found"));

        mockMvc.perform(post("/api/cars/999/rent"))
                .andExpect(status().isBadRequest());

        verify(carService, times(1)).rentCar(999L);
    }
}
