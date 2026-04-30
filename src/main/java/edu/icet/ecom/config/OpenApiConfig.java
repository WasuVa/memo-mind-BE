package edu.icet.ecom.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI memoMindOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("MemoMind API")
                        .version("1.0.0")
                        .description("REST API for MemoMind - Notes & Authentication Application")
                        .contact(new Contact()
                                .name("MemoMind Support")
                                .email("support@memomind.com")
                                .url("https://memomind.com")));
    }
}
