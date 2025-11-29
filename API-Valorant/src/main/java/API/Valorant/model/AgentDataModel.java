package API.Valorant.model;

import API.Valorant.entity.Agent;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AgentDataModel {
    private Agent data;
}
