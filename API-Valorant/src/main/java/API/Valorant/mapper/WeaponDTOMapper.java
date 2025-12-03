package API.Valorant.mapper;

import API.Valorant.client.response.WeaponResponse;
import API.Valorant.dto.WeaponDTO;
import lombok.experimental.UtilityClass;

@UtilityClass
public class WeaponDTOMapper {

    public WeaponDTO map(WeaponResponse weaponResponse) {
        return WeaponDTO
                .builder()
                .uuid(weaponResponse.getUuid())
                .category(weaponResponse.getCategory())
                .displayName(weaponResponse.getDisplayName())
                .build();
    }

}
