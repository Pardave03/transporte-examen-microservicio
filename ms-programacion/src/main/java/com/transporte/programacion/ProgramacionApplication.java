package com.transporte.programacion;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ProgramacionApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProgramacionApplication.class, args);
    }
}
