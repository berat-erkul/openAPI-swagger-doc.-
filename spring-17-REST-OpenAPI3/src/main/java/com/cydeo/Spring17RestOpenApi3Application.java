package com.cydeo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@OpenAPIDefinition(
        info = @Info(
                title = "Cydeo Application OpenAPI",
                description = "Cydeo Application API Documentation",
                version = "v1",
                contact = @Contact(
                        name = "Mike",
                        email = "mike@cydeo.com",
                        url = "https://cydeo.com"
                )
        ),
        servers = {
                @Server(
                        url = "dev.cydeo.com",
                        description = "Developer Server"
                        ),
                @Server(
                        url = "qa.cydeo.com",
                        description = "Testing Server"
                )
        }
)
@SpringBootApplication
public class Spring17RestOpenApi3Application {

    public static void main(String[] args) {
        SpringApplication.run(Spring17RestOpenApi3Application.class, args);
    }


    @Bean
    public ModelMapper mapper() {
        return new ModelMapper();
    }

}
