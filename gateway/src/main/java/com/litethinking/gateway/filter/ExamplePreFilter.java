package com.litethinking.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class ExamplePreFilter implements GlobalFilter, Ordered {
    private static final Logger log = LoggerFactory.getLogger(ExamplePreFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // Código ANTES de chain.filter() = PRE
        log.info("Esto se ejecuta ANTES");

        return chain.filter(exchange); // Aquí se envía al microservicio
    }

    @Override
    public int getOrder() {
        return -1; // Ejecuta primero
    }
}
