package com.example.mvcdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MvcDemoApplication {

    public static void main(String[] args) {

        SpringApplication.run(MvcDemoApplication.class, args);
        System.out.println("\nMvcDemoApplication started\nGoto http://localhost:8080/\nOr the same in postman\n");
    }

}
