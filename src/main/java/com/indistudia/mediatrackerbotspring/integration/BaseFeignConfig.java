package com.indistudia.mediatrackerbotspring.integration;

import com.indistudia.mediatrackerbotspring.config.BusinessLogicProperties;
import feign.Logger;
import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;

public class BaseFeignConfig {
    @Bean
    public Logger.Level feignLoggerLevel() {
        return Logger.Level.FULL;
    }

    @Bean
    public Logger feignLogger() {
        return new SimpleFeignLogger();
    }

    @Bean
    public RequestInterceptor kinopoiskFeignRequestInterceptor(BusinessLogicProperties businessLogicProperties) {
        return template -> {
            template.header(
                    "Content-Type", "application/json"
            );
        };
    }
}
