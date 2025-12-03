package API.Valorant.service;

import API.Valorant.client.ValorantClient;
import API.Valorant.client.response.AgentResponse;
import API.Valorant.dto.AgentDTO;
import API.Valorant.mapper.AgentDTOMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ValorantAgentService {

    @Autowired
    private ValorantClient valorantClient;

    // lista todos os agentes
    public List<AgentDTO> getAllAgents() {
        List<AgentResponse> agentResponseList = valorantClient.getAllAgents();

        List<AgentDTO> agentDTOList =
                agentResponseList
                        .stream()
                        .map(agentResponse -> AgentDTOMapper.map(agentResponse))
                        .collect(Collectors.toList());

        return agentDTOList;
    }

    // busca um único agente pelo UUID
    public AgentDTO getAgentByUuid(String uuid) {
        AgentResponse agentResponse = valorantClient.getAgentByUuid(uuid);

        return AgentDTOMapper.map(agentResponse);
    }

}
