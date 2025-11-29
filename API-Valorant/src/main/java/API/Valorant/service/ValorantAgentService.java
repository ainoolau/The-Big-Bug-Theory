package API.Valorant.service;

import API.Valorant.entity.Agent;
import API.Valorant.model.AllAgentsDataModel;
import API.Valorant.model.AgentDataModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.List;

@Service
public class ValorantAgentService {

    private final RestTemplate restTemplate;

    @Value("${valorant.api.url.base}")
    private String baseUrl;

    public ValorantAgentService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // lista todos os agentes
    public List<Agent> getAllAgents() {
        String url = baseUrl + "/agents";
        AllAgentsDataModel response = restTemplate.getForObject(url, AllAgentsDataModel.class);

        if (response != null) {
            return response.getData();
        }

        return List.of();
    }

    // busca um único agente pelo UUID
    public Agent getAgentByUuid(String uuid) {
        String url = baseUrl + "/agents/" + uuid;

        AgentDataModel response = restTemplate.getForObject(url, AgentDataModel.class);

        if (response != null) {
            return response.getData();
        }

        return null;
    }
}
