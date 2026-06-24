package com.rafael.cepapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CepApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(CepApiApplication.class, args);
    }
}
