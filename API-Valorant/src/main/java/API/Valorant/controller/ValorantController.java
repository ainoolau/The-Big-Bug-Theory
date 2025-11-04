package API.Valorant.controller;

import API.Valorant.dto.GetAgentResponseDTO;
import API.Valorant.client.ValorantClient;
import API.Valorant.dto.GetWeaponResponseDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/api/valorant"})
public class ValorantController {
    private final ValorantClient valorantClient;

    public ValorantController(ValorantClient valorantClient) {
        this.valorantClient = valorantClient;
    }

    @GetMapping("/agents")
    public GetAgentResponseDTO getAgents() {
        return this.valorantClient.getAgents();
    }

    @GetMapping("/weapons")
    public GetWeaponResponseDTO getWeapons() {
        return this.valorantClient.getWeapons();
    }

}
