package com.pluralsight.springExercise2;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.Random;

@Scope("singleton")
@Service
public class CoffeeShopService {

    public String takeOrder(String coffee){
        return "what would you like to order?";
    }
    @Bean
    public String serveOrder(){
        return "Here is your order";
    }

    private int random = new Random().nextInt(1000);

    public int getRandom() {
        return random;
    }

    public void setRandom(int random) {
        this.random = random;
    }
}
