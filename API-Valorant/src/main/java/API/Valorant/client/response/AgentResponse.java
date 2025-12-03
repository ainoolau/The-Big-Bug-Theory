package API.Valorant.client.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AgentResponse {
    private String uuid;
    private String displayName;
    private String description;
    private List<AbilityResponse> abilities;
}
