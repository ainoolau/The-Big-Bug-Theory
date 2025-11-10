package API.Valorant.service;

import API.Valorant.entity.Weapon;
import API.Valorant.repository.WeaponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ValorantService {

    @Autowired
    private WeaponRepository weaponRepository;

    public Weapon getWeaponByUuid(UUID uuid) {
        return weaponRepository.findById(uuid)
                .orElseThrow(() -> new RuntimeException("Arma não encontrada"));
    }
}

