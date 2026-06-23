package io.spring;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

  @Bean
  public OpenAPI openAPI() {
    return new OpenAPI()
        .info(
            new Info()
                .title("Realworld Example App API")
                .description("Spring Boot implementation of Realworld.io API with REST + GraphQL")
                .version("1.0.0")
                .contact(
                    new Contact()
                        .name("Development Team")
                        .url(
                            "https://github.com/celimar-oliveira-globant/spring-boot-realworld-example-app"))
                .license(
                    new License().name("MIT License").url("https://opensource.org/licenses/MIT")));
  }
}
