package com.app.service;

import com.app.entity.CoffeeData;
import com.app.repository.CoffeeDataRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CoffeeDataServiceTest {

    @Mock
    private CoffeeDataRepository coffeeDataRepository;

    @InjectMocks
    private CoffeeDataService coffeeDataService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

//    @Test
//    void testGetAllCoffee_ReturnsList() {
//        CoffeeData c1 = new CoffeeData(1, "Espresso", "Strong coffee", 100.0);
//        CoffeeData c2 = new CoffeeData(2, "Latte", "Milk coffee", 150.0);
//
//        when(coffeeDataRepository.findAll()).thenReturn(Arrays.asList(c1, c2));
//
//        List<CoffeeData> result = coffeeDataService.getAllCoffee();
//        assertEquals(2, result.size());
//        assertEquals("Espresso", result.get(0).getName());
//    }

//    @Test
//    void testGetCoffeeById_Found() {
//        CoffeeData c1 = new CoffeeData(1, "Espresso", "Strong coffee", 100.0);
//        when(coffeeDataRepository.findById(1)).thenReturn(Optional.of(c1));
//
//        CoffeeData result = coffeeDataService.getCoffeeById(1);
//        assertNotNull(result);
//        assertEquals("Espresso", result.getName());
//    }

    @Test
    void testGetCoffeeById_NotFound() {
        when(coffeeDataRepository.findById(99)).thenReturn(Optional.empty());

        CoffeeData result = coffeeDataService.getCoffeeById(99);
        assertNull(result);
    }

//    @Test
//    void testAddCoffee_Success() {
//        CoffeeData c1 = new CoffeeData(1, "Espresso", "Strong coffee", 100.0);
//        when(coffeeDataRepository.save(c1)).thenReturn(c1);
//
//        CoffeeData result = coffeeDataService.addCoffee(c1);
//        assertEquals("Espresso", result.getName());
//    }

//    @Test
//    void testUpdateCoffee_Found() {
//        CoffeeData existing = new CoffeeData(1, "Espresso", "Strong coffee", 100.0);
//        CoffeeData updated = new CoffeeData(1, "Latte", "Milk coffee", 150.0);
//
//        when(coffeeDataRepository.findById(1)).thenReturn(Optional.of(existing));
//        when(coffeeDataRepository.save(existing)).thenReturn(updated);
//
//        CoffeeData result = coffeeDataService.updateCoffee(1, updated);
//        assertEquals("Latte", result.getName());
//        assertEquals(150.0, result.getPrice());
//    }

    @Test
    void testUpdateCoffee_NotFound() {
        CoffeeData updated = new CoffeeData(1, "Latte", "Milk coffee", 150.0);
        when(coffeeDataRepository.findById(1)).thenReturn(Optional.empty());

        CoffeeData result = coffeeDataService.updateCoffee(1, updated);
        assertNull(result);
    }

    @Test
    void testDeleteCoffee() {
        doNothing().when(coffeeDataRepository).deleteById(1);

        coffeeDataService.deleteCoffee(1);

        verify(coffeeDataRepository, times(1)).deleteById(1);
    }
}
