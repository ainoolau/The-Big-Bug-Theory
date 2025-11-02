package API.Valorant.controller;

import com.thebigbugtheory.finalproject.valorantapi.client.ValorantClient;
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

    @GetMapping({"/agents"})
    public String getAgents() {
        return this.valorantClient.getAgents();
    }
}
