package com.pluralsight.springExercise2;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class Barista extends CoffeeBean{
    public Barista(String coffeeType) {
        super(coffeeType);
    }

    public String prepareCoffee() {
        return CoffeeBean.getCoffeeType();
    }
}
