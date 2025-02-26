package sc.se.softcodesign.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")
                .allowedOrigins(
                        "http://localhost:3000",
                        "http://localhost:8081/",
                        "http://localhost:8081",
                        "http://localhost:8082/",
                        "http://localhost",
                        "http://172.16.6.15:8080",
                        "http://172.16.6.32:8080",
                        "https://office.softcode.se"
                )
                .allowedHeaders("*")
                .exposedHeaders("*")
                .allowCredentials(true);
    }
}
