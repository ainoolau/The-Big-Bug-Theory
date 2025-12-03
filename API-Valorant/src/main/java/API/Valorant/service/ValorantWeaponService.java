package API.Valorant.service;

import API.Valorant.client.ValorantClient;
import API.Valorant.client.response.WeaponResponse;
import API.Valorant.dto.WeaponDTO;
import API.Valorant.mapper.WeaponDTOMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ValorantWeaponService {

    @Autowired
    private ValorantClient valorantClient;

    // lista todas as armas
    public List<WeaponDTO> getAllWeapons() {
        List<WeaponResponse> weaponResponseList = valorantClient.getAllWeapons();

        List<WeaponDTO> weaponDTOList =
                weaponResponseList
                        .stream()
                        .map(weaponResponse -> WeaponDTOMapper.map(weaponResponse))
                        .collect(Collectors.toList());

        return weaponDTOList;
    }

    // busca uma unica arma pelo UUID
    public WeaponDTO getWeaponByUuid(String uuid) {
        WeaponResponse weaponResponse = valorantClient.getWeaponByUuid(uuid);

        return WeaponDTOMapper.map(weaponResponse);
    }

}