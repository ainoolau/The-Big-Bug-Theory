package API.Valorant.model;

import API.Valorant.entity.Weapon;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AllWeaponsDataModel {
    private List<Weapon> data;
}
