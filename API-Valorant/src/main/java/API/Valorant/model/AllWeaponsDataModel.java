package API.Valorant.model;

import API.Valorant.entity.Weapon;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class AllWeaponsDataModel {
    private List<Weapon> data;
}
