package org.example.jobscraperapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class JobScraperApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobScraperApiApplication.class, args);
    }

}
