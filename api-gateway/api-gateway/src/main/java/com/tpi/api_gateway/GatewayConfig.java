package com.tpi.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()

                // 1. Ruta para servicio-gestion
                .route("servicio-gestion-route", r -> r
                        .path("/gestion/**")                 // matchea /gestion/...
                        // SIN stripPrefix(1)
                        .uri("http://servicio-gestion:8081")) // le manda /gestion/...

                // 2. Ruta para servicio-logistica
                .route("servicio-logistica-route", r -> r
                        .path("/logistica/**")
                        // SIN stripPrefix(1) si logistica también tiene context-path /logistica
                        .uri("http://servicio-logistica:8082"))

                // 3. Ruta para integraciones (lo dejamos igual por ahora)
                .route("servicio-integraciones-route", r -> r
                        .path("/integraciones/**")
                        .uri("http://servicio-logistica:8082"))

                .build();
    }
}
