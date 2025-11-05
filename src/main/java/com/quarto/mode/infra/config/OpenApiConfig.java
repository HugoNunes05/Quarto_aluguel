package com.quarto.mode.infra.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API do meu projeto")
                        .description("Documentação gerada automaticamente pelo OpenAPI + SpringDoc")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Hugo Nunes")
                                .email("Hugooliveiranunes902@gmail.com")
                        )
                );
    }
}
