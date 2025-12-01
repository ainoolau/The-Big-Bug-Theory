package API.User.config;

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
                        .title("API Crud Usuário")
                        .description("Projeto final Geração Caldeira 2025")
                        .version("1.0")
                        .contact(new Contact()
                                .name("The Big Bug Theory")
                        )
                );
    }
}
