package API.Valorant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ValorantWeaponService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${valorant.api.url.base}")
    private String baseUrl;

}
