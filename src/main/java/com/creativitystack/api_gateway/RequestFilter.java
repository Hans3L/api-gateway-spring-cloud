package com.creativitystack.api_gateway;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Component
public class RequestFilter implements GlobalFilter, Ordered {

    public static final String X_APIGATEWAY_ID = "X-apigateway-ID";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String  uuid = UUID.randomUUID().toString();
        log.info("Ejecutando RequestFilter - Agregando header: {}={}", X_APIGATEWAY_ID, uuid);
        ServerHttpRequest request = exchange.getRequest()
                .mutate()
                .header(X_APIGATEWAY_ID, uuid)
                .build();
        ServerWebExchange newExchange = exchange.mutate()
                .request(request)
                .build();
        return chain.filter(newExchange);
    }

    @Override
    public int getOrder() {
        return 0;
    }
}
