package edu.yourschool;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "edu.yourschool")
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}