package API.Valorant.stub.response;

import API.Valorant.client.response.WeaponResponse;

public class WeaponResponseStub {

    public static WeaponResponse create() {
        return WeaponResponse
                .builder()
                .displayName("Odin")
                .category("EEquippableCategory::Heavy")
                .uuid("63e6c2b6-4a8e-869c-3d4c-e38355226584")
                .build();
    }

}
