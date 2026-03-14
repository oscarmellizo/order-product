package com.litethinking.orders.config;

import feign.RequestInterceptor;
import org.slf4j.MDC;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignConfig {

    @Bean
    public RequestInterceptor requestInterceptor() {
        return requestTemplate -> {
            String correlationId = MDC.get("X-Correlation-Id");
            if (correlationId != null) {
                requestTemplate.header("X-Correlation-Id", correlationId);
                System.out.println("Feign propagando correlation-id: " + correlationId);
            } else {
                System.out.println("Feign NO encontró correlation-id en MDC");
            }
        };
    }
}
