package com;

import com.builder.model.A;
import com.builder.model.TravelBooking;
import com.builder.pattern.ABuilder;
import com.builder.pattern.TravelBookingBuilder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BuilderDesignPatternApplication {

    public static void main(String[] args) {
        SpringApplication.run(BuilderDesignPatternApplication.class, args);
    }

    @Bean
    CommandLineRunner builderDemoRunner() {
        return args -> {
            System.out.println("=== Builder Design Pattern Demo ===");
            A pair = new ABuilder().setA(100).setB(200).build();
            System.out.println("Task 1 -> " + pair);

            TravelBooking booking1 = new TravelBookingBuilder()
                    .setSource("Pune")
                    .setDestination("Hyderabad")
                    .setPassengers(3)
                    .setTravelClass("AC")
                    .build();

            TravelBooking booking2 = new TravelBookingBuilder()
                    .setSource("Hyderabad")
                    .setDestination("Bengaluru")
                    .setPassengers(2)
                    .setTravelClass("Business")
                    .build();

            System.out.println("Task 2 Booking 1 -> " + booking1);
            System.out.println("Task 2 Booking 2 -> " + booking2);
        };
    }
}
