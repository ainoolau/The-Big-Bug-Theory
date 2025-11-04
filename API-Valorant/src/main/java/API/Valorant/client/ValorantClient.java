package API.Valorant.client;

import API.Valorant.dto.GetAgentResponseDTO;
import API.Valorant.dto.GetWeaponResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ValorantClient {
    private static final String apiUrl = "https://valorant-api.com/v1";
    private final RestTemplate restTemplate;

    @Autowired
    public ValorantClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public GetAgentResponseDTO getAgents() {
        String url = apiUrl + "/agents";
        ResponseEntity<GetAgentResponseDTO> response = restTemplate.getForEntity(url, GetAgentResponseDTO.class);
        return response.getBody();
    }
    public GetWeaponResponseDTO getWeapons() {
        String url = apiUrl + "/weapons";
        ResponseEntity<GetWeaponResponseDTO> response = restTemplate.getForEntity(url, GetWeaponResponseDTO.class);
        return response.getBody();
    }
}