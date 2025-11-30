package API.Valorant.controller;

import API.Valorant.entity.Agent;
import API.Valorant.service.ValorantAgentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/valorant/agents")
@Tag(
        name = "Agentes",
        description = "Endpoints para consulta de agentes do Valorant"
)
public class ValorantAgentController {

    private final ValorantAgentService valorantAgentService;

    public ValorantAgentController(ValorantAgentService valorantAgentService) {
        this.valorantAgentService = valorantAgentService;
    }

    @GetMapping
    public List<Agent> getAllAgents(){
        return  valorantAgentService.getAllAgents();
    }

    @GetMapping("/{id}")
    public Agent getAgentByUUID(@PathVariable("id") String uuid){
        return valorantAgentService.getAgentByUuid(uuid);
    }
}
