package API.Valorant.controller;

import API.Valorant.entity.Agent;
import API.Valorant.entity.Weapon;
import API.Valorant.service.ValorantAgentService;
import API.Valorant.service.ValorantWeaponService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/valorant")
public class ValorantController {

    @Autowired
    private ValorantWeaponService valorantWeaponService;

    @Autowired
    private ValorantAgentService valorantAgentService;

    // armas
    @GetMapping("/weapons")
    public List<Weapon> getAllWeapons() {
        return valorantWeaponService.getAllWeapons();
    }

    @GetMapping("/weapon/{uuid}")
    public Weapon getWeaponByUuid(@PathVariable String uuid) {
        return valorantWeaponService.getWeaponByUuid(uuid);
    }

    // agentes
    @GetMapping("/agents")
    public List<Agent> getAllAgents() {
        return valorantAgentService.getAllAgents();
    }

    @GetMapping("/agent/{uuid}")
    public Agent getAgentByUuid(@PathVariable String uuid) {
        return valorantAgentService.getAgentByUuid(uuid);
    }
}
