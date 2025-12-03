package API.Valorant.controller;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.eq;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import API.Valorant.dto.WeaponDTO;
import API.Valorant.service.ValorantWeaponService;
import API.Valorant.stub.dto.WeaponDTOStub;

@ExtendWith(MockitoExtension.class)
class ValorantWeaponControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ValorantWeaponService valorantWeaponService;

    @InjectMocks
    private ValorantWeaponController valorantWeaponController;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(valorantWeaponController).build();
    }

    @Test
    @DisplayName("GET /api/valorant/weapons deve retornar 200 e lista de armas")
    void getAllWeapons_deveRetornarListaDeArmasComStatus200() throws Exception {
        // given
        WeaponDTO weapon = WeaponDTOStub.create();
        List<WeaponDTO> weaponDTOList = Collections.singletonList(weapon);

        when(valorantWeaponService.getAllWeapons()).thenReturn(weaponDTOList);

        // when / then
        mockMvc.perform(get("/api/valorant/weapons"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                // valida tamanho da lista
                .andExpect(jsonPath("$", hasSize(1)))
                // valida campos do primeiro elemento
                .andExpect(jsonPath("$[0].displayName").value("Odin"))
                .andExpect(jsonPath("$[0].category").value("EEquippableCategory::Heavy"))
                .andExpect(jsonPath("$[0].uuid").value("63e6c2b6-4a8e-869c-3d4c-e38355226584"));

        verify(valorantWeaponService, times(1)).getAllWeapons();
    }

    @Test
    @DisplayName("GET /api/valorant/weapons/{uuid} deve retornar 200 e a arma correspondente")
    void getWeaponByID_deveRetornarArmaComStatus200() throws Exception {
        // given
        String uuid = "algum-uuid";
        WeaponDTO weaponDTO = WeaponDTOStub.create();
        when(valorantWeaponService.getWeaponByUuid(uuid)).thenReturn(weaponDTO);

        // when/ then
        mockMvc.perform(get("/api/valorant/weapons/{uuid}", uuid))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                .andExpect(jsonPath("$.displayName").value(weaponDTO.getDisplayName()))
                .andExpect(jsonPath("$.category").value(weaponDTO.getCategory()))
                .andExpect(jsonPath("$.uuid").value(weaponDTO.getUuid()));

        verify(valorantWeaponService, times(1)).getWeaponByUuid(eq(uuid));
    }
}