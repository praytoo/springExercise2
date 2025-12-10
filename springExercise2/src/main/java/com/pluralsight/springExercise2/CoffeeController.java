package com.pluralsight.springExercise2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("coffee")
public class CoffeeController {
    private CoffeeShopService service;

    public CoffeeController(CoffeeShopService service) {
        this.service = service;
    }

    @GetMapping("/order/{coffeeName}")
    public String orderCoffee(@PathVariable String coffee){
        return service.takeOrder(coffee) + service.getRandom();
    }

    @GetMapping("/serve")
    public String serveOrder(){
        return service.serveOrder() + service.getRandom();
    }
}
