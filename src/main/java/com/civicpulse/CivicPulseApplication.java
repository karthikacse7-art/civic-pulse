
package com.civicpulse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CivicPulseApplication {

    public static void main(String[] args) {

        SpringApplication.run(
            CivicPulseApplication.class, args
        );

        System.out.println(
            "CIVIC PULSE APPLICATION STARTED SUCCESSFULLY!"
        );
    }
}
