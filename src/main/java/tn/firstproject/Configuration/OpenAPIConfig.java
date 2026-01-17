package tn.firstproject.Configuration;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class OpenAPIConfig {

    @Bean
    public OpenAPI springShopOpenAPI() {
        return new OpenAPI().info(infoAPI());
    }

    public Info infoAPI() {
        return new Info().title("Kaddem").description("TP").contact(contactAPI());
    }

    public Contact contactAPI() {
        return new Contact().name("Yassine").email("my-email").url("url");
    }

    @Bean
    public GroupedOpenApi productPublicApi() {
        return GroupedOpenApi.builder()
                .group("etudiant")
                .pathsToMatch("/etudiant/**", "/equipe/**", "/universite/**", "/dep/**", "/contrat/**")
                .pathsToExclude("**")
                .build();

    }

}
