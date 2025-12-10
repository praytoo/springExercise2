package com.pluralsight.springExercise2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.beans.Beans;

@SpringBootApplication
public class SpringExercise2Application {

	public static void main(String[] args) {
		SpringApplication.run(SpringExercise2Application.class, args);
        System.out.println("Beans: ");
	}

}
