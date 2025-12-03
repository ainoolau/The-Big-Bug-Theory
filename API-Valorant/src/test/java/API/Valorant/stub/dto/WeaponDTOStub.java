package API.Valorant.stub.dto;

import API.Valorant.dto.WeaponDTO;

public class WeaponDTOStub {

    public static WeaponDTO create() {
        return WeaponDTO
                .builder()
                .displayName("Odin")
                .category("EEquippableCategory::Heavy")
                .uuid("63e6c2b6-4a8e-869c-3d4c-e38355226584")
                .build();
    }
}
