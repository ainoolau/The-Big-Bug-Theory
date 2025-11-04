package API.Valorant.service;

import API.Valorant.client.ValorantClient;
import API.Valorant.dto.AgentResponseDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ValorantService {

    private final ValorantClient valorantClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public ValorantService(ValorantClient valorantClient) {
        this.valorantClient = valorantClient;
    }

    public List<AgentResponseDTO> getAgentsAndAbilities() {
        try {
            String json = valorantClient.getAgents();
            JsonNode root = mapper.readTree(json);
            JsonNode data = root.get("data");

            List<AgentResponseDTO> list = new ArrayList<>();

            if (data.isArray()) {
                for (JsonNode agent : data) {
                    String name = agent.get("displayName").asText();

                    List<String> abilities = new ArrayList<>();
                    JsonNode abilitiesNode = agent.get("abilities");
                    if (abilitiesNode != null && abilitiesNode.isArray()) {
                        for (JsonNode ability : abilitiesNode) {
                            String abilityName = ability.get("displayName").asText();
                            if (abilityName != null && !abilityName.isBlank()) {
                                abilities.add(abilityName);
                            }
                        }
                    }

                    list.add(new AgentResponseDTO(name, abilities));
                }
            }
            return list;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao processar dados da API do Valorant: " + e.getMessage());
        }
    }
}
