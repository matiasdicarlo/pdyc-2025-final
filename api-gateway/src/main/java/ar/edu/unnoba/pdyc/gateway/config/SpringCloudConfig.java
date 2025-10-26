package ar.edu.unnoba.pdyc.gateway.config;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringCloudConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SpringCloudConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("auth-service", r -> r.path("/admin/login")
                        .filters(f -> f.stripPrefix(0))
                        .uri("lb://auth-service"))

                // Rutas hacia Event Service
                .route("event-service", r -> r.path("/admin/events/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://event-service"))

                // Rutas hacia Artist Service
                .route("artist-service", r -> r.path("/admin/artists/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://artist-service"))

                //Ruta hacia User Service, login sin filtro
                .route("user-login", r -> r.path("/users/login")
                        .filters(f -> f.stripPrefix(0))
                        .uri("lb://user-service"))

                //Ruta hacia User Service, register sin filtro
                .route("user-register", r -> r.path("/users/register")
                        .filters(f -> f.stripPrefix(0))
                        .uri("lb://user-service"))

                //Rutas hacia User Service User general con filtro
                .route("user-service", r -> r.path("/users/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("lb://user-service"))

                // Rutas hacia Event Service Publicas
                .route("event-service", r -> r.path("/events/**")
                        .uri("lb://event-service"))

                // Rutas hacia Artist Service Publicas
                .route("artist-service", r -> r.path("/artists/**")
                        .uri("lb://artist-service"))

                .build();
    }
}
