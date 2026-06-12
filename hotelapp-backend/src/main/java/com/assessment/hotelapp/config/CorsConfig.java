package com.assessment.hotelapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    /**
     * TODO: completare la configurazione CORS per permettere le chiamate dal frontend Angular
     * che gira su http://localhost:4200
     *
     * Devi:
     * - applicare la configurazione a tutti i path ("/**")
     * - permettere le origini da http://localhost:4200
     * - permettere i metodi HTTP: GET, POST, PUT, DELETE
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:4200")
                        .allowedMethods("GET", "POST", "PUT", "DELETE");
            }
        };
    }
}