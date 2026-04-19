package com.indistudia.mediatrackerbotspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@ConfigurationPropertiesScan
@EnableFeignClients
public class MediaTrackerBotSpringApplication {

    static void main(String[] args) {
        SpringApplication.run(MediaTrackerBotSpringApplication.class, args);
    }
}
