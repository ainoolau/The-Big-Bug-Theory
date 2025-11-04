package API.Valorant.dto;

import API.Valorant.entity.Weapon;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GetWeaponResponseDTO {
    private List<Weapon> data;

    public List<Weapon> getData() {
        return data;
    }

    public void setData(List<Weapon> data) {
        this.data = data;
    }
}