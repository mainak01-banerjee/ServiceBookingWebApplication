package in.astrosatyaski.Web.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Apply CORS to this endpoint
                        .allowedOrigins("https://www.astrosatyaki.in","https://astrosatyaki.in","http://localhost:8080","https://localhost:8080") // Allow only this origin
                        .allowedMethods("POST","OPTIONS") // Allow necessary methods
                        .allowedHeaders("*") // Allow all headers
                        .allowCredentials(true); // If you are using cookies or authentication
            }
        };
    }
}
