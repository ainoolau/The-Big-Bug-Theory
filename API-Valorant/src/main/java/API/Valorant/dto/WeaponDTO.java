package API.Valorant.dto;

import API.Valorant.client.response.AgentResponse;
import lombok.experimental.UtilityClass;

@UtilityClass
public class AgentResponseDTOMapper {

    public AgentResponseDTO map(AgentResponse agentResponse){
        return AgentResponseDTO
                .builder()
                .uuid(agentResponse.getUuid())
                .displayName(agentResponse.getDisplayName())
                .description(agentResponse.getDescription())
                .build();
    }

}