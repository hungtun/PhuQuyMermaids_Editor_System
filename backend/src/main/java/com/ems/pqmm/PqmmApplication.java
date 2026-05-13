package com.ems.pqmm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PqmmApplication {

    public static void main(String[] args) {
        SpringApplication.run(PqmmApplication.class, args);
    }
}
