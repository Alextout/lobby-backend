package de.htwberlin.lobby;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Allows the frontend (running on a different origin) to call this API.
 * Allowed origins come from the FRONTEND_URLS environment variable
 * (comma-separated), defaulting to the local Vite dev server.
 */
@Configuration
public class CorsConfig implements WebMvcConfigurer {

    @Value("${lobby.frontend-urls}")
    private String[] frontendUrls;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(frontendUrls)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS");
    }
}
