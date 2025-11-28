package API.Valorant.client;

import org.springframework.beans.factory.annotation.Value;

public class ValorantClient {

    @Value("${valorant.api.url.base}")
    private String baseUrl;

}
