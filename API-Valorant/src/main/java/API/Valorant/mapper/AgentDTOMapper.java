package API.Valorant.mapper;

import API.Valorant.client.response.AgentResponse;
import API.Valorant.dto.AgentDTO;
import lombok.experimental.UtilityClass;

import java.util.stream.Collectors;

@UtilityClass
public class AgentDTOMapper {

    public AgentDTO map(AgentResponse agentResponse) {
        return AgentDTO
                .builder()
                .uuid(agentResponse.getUuid())
                .displayName(agentResponse.getDisplayName())
                .description(agentResponse.getDescription())
                .abilities(agentResponse.getAbilities()
                        .stream()
                        .map(abilityResponse -> AbilityDTOMapper.map(abilityResponse))
                        .collect(Collectors.toList())) //stream p interar cada posicao do array pq sao abilitIES
                .build();
    }

}
