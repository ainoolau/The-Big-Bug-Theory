package API.Valorant.dto;

import API.Valorant.entity.Agent;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetAgentResponseDTO {
    private List<Agent> data;

    public List<Agent> getData() {
        return data;
    }

    public void setData(List<Agent> data) {
        this.data = data;
    }
}