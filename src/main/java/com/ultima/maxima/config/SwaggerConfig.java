package com.ultima.maxima.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI config(){
        return new OpenAPI()
                .info(
                new Info().title("Journal App APIs")
                        .description("Created By Ultima")
                )
                .tags(Arrays.asList(
                        new Tag().name("Public APIs"),
                        new Tag().name("Journal Entries"),
                        new Tag().name("User APIs"),
                        new Tag().name("ADMIN APIs")
                ));

    }
}
