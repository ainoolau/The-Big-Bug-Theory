package API.Valorant.dto;

import java.util.List;

public record AgentResponseDTO(
        String name,
        List<String> abilities
) {}
