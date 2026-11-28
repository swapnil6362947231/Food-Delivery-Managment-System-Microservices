package com.example.demo.config;



import com.example.demo.filter.JwtAuthenticationFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;

import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;

@Configuration
public class GatewayConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public GatewayConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    @Bean
    public RouterFunction<ServerResponse> restaurantRoute() {

        return GatewayRouterFunctions.route("restaurant-service")
                .route(
                        org.springframework.web.servlet.function.RequestPredicates.path("/restaurants/**"),
                        HandlerFunctions.http()
                )
                .before(uri("http://placeholder"))
                .filter(lb("RESTAURANT-SERVICE"))
                .filter(jwtAuthenticationFilter)
                .build();
    }
    
    
    
    @Bean
    public RouterFunction<ServerResponse> orderRoute() {

        return GatewayRouterFunctions.route("order-service")
                .route(
                        org.springframework.web.servlet.function.RequestPredicates.path("/orders/**"),
                        HandlerFunctions.http()
                )
                .before(uri("http://placeholder"))
                .filter(lb("ORDER-SERVICE"))
                .filter(jwtAuthenticationFilter)
                .build();
    }
    
    @Bean
    public RouterFunction<ServerResponse> inventoryRoute() {

        return GatewayRouterFunctions.route("inventory-service")
                .route(
                        org.springframework.web.servlet.function.RequestPredicates
                                .path("/inventory/**"),
                        HandlerFunctions.http()
                )
                .before(uri("http://placeholder"))
                .filter(lb("INVENTORY-SERVICE"))
                .filter(jwtAuthenticationFilter)
                .build();
    }
    
    
    @Bean
    public RouterFunction<ServerResponse> authRoute() {

        return GatewayRouterFunctions.route("auth-service")
                .route(
                        org.springframework.web.servlet.function.RequestPredicates
                                .path("/auth/**"),
                        HandlerFunctions.http()
                )
                .before(uri("http://placeholder"))
                .filter(lb("AUTH-SERVICE"))
                .build();
    }
    
    
    @Bean
    public RouterFunction<ServerResponse> notificationRoute() {

        return GatewayRouterFunctions.route("notification-service")
                .route(
                        org.springframework.web.servlet.function.RequestPredicates
                                .path("/notifications/**"),
                        HandlerFunctions.http()
                )
                .before(uri("http://placeholder"))
                .filter(lb("NOTIFICATION-SERVICE"))
                .filter(jwtAuthenticationFilter)
                .build();
    }
    
    
}