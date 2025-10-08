package com.example.licensemanager.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("LicenseManager API")
                        .version("1.0")
                        .description("Software Product License Management RESTful API built with Spring Boot and MongoDB.")
                        .termsOfService("http://swagger.io/terms/")
                        .contact(new Contact().name("ParcelFlow Team").email("support@parcelflow.com"))
                        .license(new License().name("Apache 2.0").url("http://springdoc.org")));
    }
}