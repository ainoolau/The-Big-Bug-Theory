package API.Valorant.model;

import API.Valorant.entity.Agent;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class AllAgentsDataModel {
    private List<Agent> data;
}
