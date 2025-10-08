package com.example.licensemanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LicensemanagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(LicensemanagerApplication.class, args);
    }

}
