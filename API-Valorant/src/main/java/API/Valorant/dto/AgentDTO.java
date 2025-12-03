package API.Valorant.dto;

import API.Valorant.client.response.AbilityResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AgentResponseDTO {
    public String uuid;
    public String displayName;
    public String description;
    public List<AbilityResponse> abilities;
}
