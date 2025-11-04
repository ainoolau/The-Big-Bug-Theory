package API.Valorant.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class Agent {
    private String uuid;
    private String displayName;
    private String description;
    private List<Ability> abilities;
}
