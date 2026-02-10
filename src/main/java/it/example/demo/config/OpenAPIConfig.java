package it.example.demo.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API template")
                .version("1.0.0")
                .description("API REST completa sviluppata con Spring Boot per gestione di utenti, con supporto per database PostgreSQL (Supabase) e H2.")
                .contact(new Contact()
                    .name("dino-996")
                    .email("davidesabia22@gmail.com")));
    }
}
