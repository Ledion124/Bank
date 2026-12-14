package ch.bbw.web;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Globale Web-Konfiguration des Backends: erlaubt CORS für das Frontend.
 *
 * <p>
 * Das Frontend läuft im Vite-Dev-Server auf einer anderen Herkunft
 * (http://localhost:5173) als das Backend (http://localhost:8080). Ohne diese
 * Freigabe blockiert der Browser die Anfragen. Die Konfiguration gilt global
 * für alle Pfade, damit nicht jeder Controller {@code @CrossOrigin} braucht.
 * </p>
 *
 * @author Louis Engel
 * @version 1.0
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * Herkunft des Vite-Dev-Servers, der während der Entwicklung das Frontend ausliefert.
     */
    static final String FRONTEND_ORIGIN = "http://localhost:5173";

    /**
     * Erlaubt dem Frontend den Zugriff auf alle Pfade des Backends.
     *
     * @param registry Registry, in der Spring die CORS-Regeln sammelt
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOrigins(FRONTEND_ORIGIN)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS");
    }
}
