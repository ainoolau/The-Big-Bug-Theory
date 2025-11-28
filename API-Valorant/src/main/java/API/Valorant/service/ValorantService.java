package API.Valorant.service;

import API.Valorant.entity.Agent;
import API.Valorant.entity.Weapon;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.List;

import java.util.UUID;

@Service
public class ValorantService {

    @Value("${valorant.api.url.base}")
    private String baseUrl;

}

