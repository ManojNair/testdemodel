package com.example.letsjavaapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class CoffeeController {

    @GetMapping("/coffees")
    public List<Coffee> getCoffees() {
        return Arrays.asList(
            new Coffee("Espresso", "Small", 2.50),
            new Coffee("Americano", "Medium", 3.00),
            new Coffee("Cappuccino", "Medium", 3.50),
            new Coffee("Latte", "Large", 4.00),
            new Coffee("Mocha", "Large", 4.50)
        );
    }

}
