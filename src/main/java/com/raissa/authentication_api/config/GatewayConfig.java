package com.raissa.authentication_api.config;

import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Configuration
public class GatewayConfig {

    @Bean
    public RouterFunction<ServerResponse> loginRoute() {
        return GatewayRouterFunctions.route("login")
                .POST("/login", HandlerFunctions.forward("/api/auth/login"))
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> registerRoute() {
        return GatewayRouterFunctions.route("register")
                .POST("/register", HandlerFunctions.forward("/api/auth/register"))
                .build();
    }
}

