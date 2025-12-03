package API.Valorant.service;

import API.Valorant.client.ValorantClient;
import API.Valorant.client.response.WeaponResponse;
import API.Valorant.dto.WeaponDTO;
import API.Valorant.mapper.WeaponDTOMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ValorantWeaponServiceTest {

    @Mock
    private ValorantClient valorantClient;

    @InjectMocks
    private ValorantWeaponService valorantWeaponService;

    @Test
    void getAllWeapons_deveRetornarListaDeWeaponDTO_mapeada() {
        // given
        WeaponResponse weaponResponse1 = new WeaponResponse();
        WeaponResponse weaponResponse2 = new WeaponResponse();
        List<WeaponResponse> responseList = Arrays.asList(weaponResponse1, weaponResponse2);

        when(valorantClient.getAllWeapons()).thenReturn(responseList);

        WeaponDTO weaponDTO1 = new WeaponDTO();
        WeaponDTO weaponDTO2 = new WeaponDTO();

        // mock estático do mapper
        try (MockedStatic<WeaponDTOMapper> mapperMock = Mockito.mockStatic(WeaponDTOMapper.class)) {
            mapperMock.when(() -> WeaponDTOMapper.map(weaponResponse1)).thenReturn(weaponDTO1);
            mapperMock.when(() -> WeaponDTOMapper.map(weaponResponse2)).thenReturn(weaponDTO2);

            // when
            List<WeaponDTO> result = valorantWeaponService.getAllWeapons();

            // then
            assertNotNull(result);
            assertEquals(2, result.size());
            assertSame(weaponDTO1, result.get(0));
            assertSame(weaponDTO2, result.get(1));

            verify(valorantClient, times(1)).getAllWeapons();
            mapperMock.verify(() -> WeaponDTOMapper.map(weaponResponse1), times(1));
            mapperMock.verify(() -> WeaponDTOMapper.map(weaponResponse2), times(1));
        }
    }

    @Test
    void getWeaponByUuid_deveRetornarWeaponDTO_mapeado() {
        // given
        String uuid = "algum-uuid";
        WeaponResponse weaponResponse = new WeaponResponse();
        WeaponDTO weaponDTO = new WeaponDTO();

        when(valorantClient.getWeaponByUuid(uuid)).thenReturn(weaponResponse);

        try (MockedStatic<WeaponDTOMapper> mapperMock = Mockito.mockStatic(WeaponDTOMapper.class)) {
            mapperMock.when(() -> WeaponDTOMapper.map(weaponResponse)).thenReturn(weaponDTO);

            // when
            WeaponDTO result = valorantWeaponService.getWeaponByUuid(uuid);

            // then
            assertNotNull(result);
            assertSame(weaponDTO, result);

            verify(valorantClient, times(1)).getWeaponByUuid(uuid);
            mapperMock.verify(() -> WeaponDTOMapper.map(weaponResponse), times(1));
        }
    }
}
