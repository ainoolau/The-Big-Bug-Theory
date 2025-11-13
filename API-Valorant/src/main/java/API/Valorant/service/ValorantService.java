package API.Valorant.service;

import API.Valorant.entity.Agent;
import API.Valorant.entity.Weapon;
import API.Valorant.repository.AgentRepository;
import API.Valorant.repository.WeaponRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ValorantService {

    @Autowired
    private WeaponRepository weaponRepository;

    public Weapon getWeaponByUuid(UUID uuid) {
        return weaponRepository.findById(uuid).orElse(null);
    }

    @Autowired
    private AgentRepository agentRepository;

    public Agent getAgentByUuid(UUID uuid) {
        return agentRepository.findById(uuid).orElse(null);
    }
}

