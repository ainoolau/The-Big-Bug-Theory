package API.Valorant.mapper;

import API.Valorant.client.response.AbilityResponse;
import API.Valorant.dto.AbilityDTO;
import lombok.experimental.UtilityClass;

@UtilityClass
public class AbilityDTOMapper {

    public AbilityDTO map(AbilityResponse abilityResponse) {
        return AbilityDTO
                .builder()
                .description(abilityResponse.getDescription())
                .displayName(abilityResponse.getDisplayName())
                .slot(abilityResponse.getSlot())
                .build();
    }

}
