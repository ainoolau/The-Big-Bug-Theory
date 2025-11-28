package API.Valorant.controller;


import API.Valorant.entity.Agent;
import API.Valorant.entity.Weapon;
import API.Valorant.service.ValorantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/valorant")
public class ValorantController {

    @Autowired
    private ValorantService valorantService;

//    @GetMapping("/weapon/{uuid}")
//    public Weapon getWeaponByUuid(@PathVariable UUID uuid) {
//        return valorantService.getWeaponByUuid(uuid);
//    }
//
//    @GetMapping("/agent/{uuid}")
//    public Agent getAgentByUuid(@PathVariable UUID uuid) {
//        return valorantService.getAgentByUuid(uuid);
//    }
//
//    @GetMapping("/agent")
//    public List<Agent> getAllAgents() {
//        return valorantService.getAllAgents();
//    }

}
