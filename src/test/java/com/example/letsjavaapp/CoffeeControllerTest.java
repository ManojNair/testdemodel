package com.example.letsjavaapp;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CoffeeControllerTest {

    @Test
    void getCoffees_shouldReturnStaticListOfCoffees() {
        CoffeeController controller = new CoffeeController();
        
        List<Coffee> coffees = controller.getCoffees();
        
        assertNotNull(coffees);
        assertEquals(5, coffees.size());
        
        assertEquals("Espresso", coffees.get(0).getName());
        assertEquals("Small", coffees.get(0).getSize());
        assertEquals(2.50, coffees.get(0).getPrice());
        
        assertEquals("Americano", coffees.get(1).getName());
        assertEquals("Cappuccino", coffees.get(2).getName());
        assertEquals("Latte", coffees.get(3).getName());
        assertEquals("Mocha", coffees.get(4).getName());
    }

}
