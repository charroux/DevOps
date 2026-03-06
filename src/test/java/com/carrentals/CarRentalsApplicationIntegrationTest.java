package com.carrentals;

import com.carrentals.entities.Car;
import com.carrentals.repositories.CarRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CarRentalsApplicationIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CarRepository carRepository;

    @Test
    void testCompleteCarLifecycle() throws Exception {
        // Arrange: L'application démarre avec 8 voitures pré-chargées
        int initialCarsCount = (int) carRepository.count();

        // Act & Assert: 1. Récupérer toutes les voitures
        mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(initialCarsCount)))
                .andExpect(jsonPath("$[0].plateNumber", notNullValue()))
                .andExpect(jsonPath("$[0].brand", notNullValue()))
                .andExpect(jsonPath("$[0].price", notNullValue()));

        // Act & Assert: 2. Récupérer une voiture spécifique
        mockMvc.perform(get("/api/cars/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.available", is(true)));

        // Act & Assert: 3. Louer une voiture
        mockMvc.perform(post("/api/cars/1/rent"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available", is(false)));

        // Act & Assert: 4. Vérifier que la voiture n'est plus disponible
        mockMvc.perform(get("/api/cars/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available", is(false)));

        // Act & Assert: 5. Essayer de louer à nouveau (devrait échouer)
        mockMvc.perform(post("/api/cars/1/rent"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testApplicationStartsWithData() throws Exception {
        // Verify que l'application démarre avec des données
        mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThan(0))));
    }

    @Test
    void testErrorHandling() throws Exception {
        // Test: Requête pour voiture inexistante
        mockMvc.perform(get("/api/cars/9999"))
                .andExpect(status().isNotFound());

        // Test: Louer voiture inexistante
        mockMvc.perform(post("/api/cars/9999/rent"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void testMultipleRentalScenario() throws Exception {
        // Arrange: On va louer 2 voitures différentes

        // Act & Assert: Louer voiture 1
        mockMvc.perform(post("/api/cars/1/rent"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available", is(false)));

        // Act & Assert: Louer voiture 2
        mockMvc.perform(post("/api/cars/2/rent"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available", is(false)));

        // Act & Assert: Récupérer toutes les voitures et vérifier que 2 sont louées
        MvcResult result = mockMvc.perform(get("/api/cars"))
                .andExpect(status().isOk())
                .andReturn();

        // Count how many are available
        String content = result.getResponse().getContentAsString();
        int availableCount = content.split("\"available\":true").length - 1;
        int initial = (int) carRepository.findAll().size();

        assertEquals(initial - 2, availableCount, "Exactly 2 cars should be unavailable");
    }

    @Test
    void testCarDataValidation() throws Exception {
        // Vérifier que les voitures ont des données valides
        mockMvc.perform(get("/api/cars/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(1)))
                .andExpect(jsonPath("$.plateNumber", notNullValue()))
                .andExpect(jsonPath("$.plateNumber", not(emptyString())))
                .andExpect(jsonPath("$.brand", notNullValue()))
                .andExpect(jsonPath("$.brand", not(emptyString())))
                .andExpect(jsonPath("$.price", notNullValue()))
                .andExpect(jsonPath("$.price", greaterThan(0)))
                .andExpect(jsonPath("$.available", notNullValue()));
    }
}
