package API.Valorant.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringdocOpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API Valorant")
                        .description("API para consultar agentes, armas e habilidades do jogo Valorant")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("TheBigBugTheory")
                                .email("tbbt@valorant.com")
                        )
                );
    }
}
