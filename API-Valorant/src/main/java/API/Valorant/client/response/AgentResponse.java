package API.Valorant.client.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AgentResponse {
    private String uuid;
    private String displayName;
    private String description;
    private List<AbilityResponse> abilities;
}
