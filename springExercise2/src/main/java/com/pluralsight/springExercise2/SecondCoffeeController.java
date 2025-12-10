package com.pluralsight.springExercise2;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("coffees")
public class SecondCoffeeController {
        private CoffeeShopService service;

        public SecondCoffeeController(CoffeeShopService service) {
            this.service = service;
        }

        @GetMapping("/ordering/{coffeeName}")
        public String orderCoffee2(@PathVariable String coffee){
            return service.takeOrder(coffee) + service.getRandom();
        }

        @GetMapping("/service")
        public String serveOrder2(){
            return service.serveOrder() + service.getRandom();
        }
}
