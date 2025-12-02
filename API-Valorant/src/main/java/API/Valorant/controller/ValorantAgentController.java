package API.Valorant.controller;

import API.Valorant.dto.AgentResponseDTO;
import API.Valorant.dto.ErrorMessage;
import API.Valorant.entity.Agent;
import API.Valorant.service.ValorantAgentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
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

    @Operation(summary = "Buscar todos os agentes", description = "Retorna uma lista de todos os agentes do Valorant.")
    @ApiResponse(responseCode = "200", description = "Lista de agentes retornada com sucesso",
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = Agent.class)))
    @GetMapping
    public List<Agent> getAllAgents(){
        return  valorantAgentService.getAllAgents();
    }

    @Operation(
            summary = "Busca um agente pelo ID (UUID)",
            description = "Retorna os dados do agente específico encontrado pelo ID (UUID).",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Agente encontrado com sucesso",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = AgentResponseDTO.class)
                            )
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Agente não encontrado",
                            content = @Content(
                                    mediaType = "application/json",
                                    schema = @Schema(implementation = ErrorMessage.class)
                            )
                    )
            }
    )
    @GetMapping("/{id}")
    public Agent getAgentByUUID(@PathVariable("id") String uuid){
        return valorantAgentService.getAgentByUuid(uuid);
    }
}