package com.indistudia.mediatrackerbotspring;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
@EnableFeignClients
public class MediaTrackerBotSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(MediaTrackerBotSpringApplication.class, args);
    }
}
