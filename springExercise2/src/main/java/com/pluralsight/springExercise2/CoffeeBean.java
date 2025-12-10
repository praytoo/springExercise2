package com.pluralsight.springExercise2;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class CoffeeBean {
    private String coffeeType;

    public void setCoffeeType(String coffeeType) {
        this.coffeeType = coffeeType;
    }

    public CoffeeBean(String coffeeType) {
        this.coffeeType = coffeeType;
    }

    public static String getCoffeeType(){
        return "Java";
    }
}
