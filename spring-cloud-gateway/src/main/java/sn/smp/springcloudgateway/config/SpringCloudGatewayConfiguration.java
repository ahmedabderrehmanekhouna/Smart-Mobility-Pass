package sn.smp.springcloudgateway.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringCloudGatewayConfiguration {
    @Bean
    RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(p -> p.path("/sm-user-service/**")
                        .uri("lb://sm-user-service"))
                .route(p -> p.path("/sm-billing-service/**")
                        .uri("lb://sm-billing-service"))
                .route(p -> p.path("/sm-mobility-pass-service/**")
                        .uri("lb://sm-pass-mobility-service"))
                .build();
    }
}