package com.todolist.Configue;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class CorsConfig {

        @Bean
        public CorsFilter corsFilter() {
            CorsConfiguration config = new CorsConfiguration();
            config.setAllowCredentials(true);
//            config.setAllowedOriginPatterns(List.of("http://localhost:8000")); // frontend origin
//            config.setAllowedOriginPatterns(List.of("*")); // temporarily allow all origins
//            config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
//            config.addAllowedHeader("*"); // allow all headers
            config.setAllowedOriginPatterns(List.of("http://localhost:8000")); // frontend
            config.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
            config.setAllowedHeaders(List.of("*")); // allow Authorization header
            config.setExposedHeaders(List.of("*")); // optional

            UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
            source.registerCorsConfiguration("/**", config);

            return new CorsFilter(source);
        }
    }


