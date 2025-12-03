package API.Valorant.controller;

import API.Valorant.dto.AgentDTO;
import API.Valorant.service.ValorantAgentService;
import API.Valorant.stub.dto.AgentDTOStub;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ValorantAgentControllerTest {

    private MockMvc mockMvc;

    @Mock
    private ValorantAgentService valorantAgentService;

    @InjectMocks
    private ValorantAgentController valorantAgentController;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(valorantAgentController).build();
    }

    @Test
    @DisplayName("GET /api/valorant/agents deve retornar 200 e lista de agentes")
    void getAllAgents_deveRetornarListaDeAgentesComStatus200() throws Exception {
        // given
        AgentDTO agentDTO = AgentDTOStub.create();
        List<AgentDTO> agentDTOList = Collections.singletonList(agentDTO);

        when(valorantAgentService.getAllAgents()).thenReturn(agentDTOList);

        // when / then
        mockMvc.perform(get("/api/valorant/agents"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                // array com 1 elemento
                .andExpect(jsonPath("$", hasSize(1)))
                // valida campos principais
                .andExpect(jsonPath("$[0].uuid").value(agentDTO.getUuid()))
                .andExpect(jsonPath("$[0].displayName").value(agentDTO.getDisplayName()))
                .andExpect(jsonPath("$[0].description").value(agentDTO.getDescription()))
                // valida abilities
                .andExpect(jsonPath("$[0].abilities", hasSize(1)))
                .andExpect(jsonPath("$[0].abilities[0].displayName")
                        .value(agentDTO.getAbilities().get(0).getDisplayName()))
                .andExpect(jsonPath("$[0].abilities[0].description")
                        .value(agentDTO.getAbilities().get(0).getDescription()))
                .andExpect(jsonPath("$[0].abilities[0].slot")
                        .value(agentDTO.getAbilities().get(0).getSlot()));

        // garante que chamou o service
        Mockito.verify(valorantAgentService, times(1)).getAllAgents();
    }

    @Test
    @DisplayName("GET /api/valorant/agents/{id} deve retornar 200 e o agente correspondente")
    void getAgentByUUID_deveRetornarAgenteComStatus200() throws Exception {
        // given
        AgentDTO agentDTO = AgentDTOStub.create();
        String uuid = agentDTO.getUuid();

        when(valorantAgentService.getAgentByUuid(uuid)).thenReturn(agentDTO);

        // when / then
        mockMvc.perform(get("/api/valorant/agents/{id}", uuid))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith("application/json"))
                // valida campos principais
                .andExpect(jsonPath("$.uuid").value(agentDTO.getUuid()))
                .andExpect(jsonPath("$.displayName").value(agentDTO.getDisplayName()))
                .andExpect(jsonPath("$.description").value(agentDTO.getDescription()))
                // valida lista de abilities
                .andExpect(jsonPath("$.abilities", hasSize(1)))
                .andExpect(jsonPath("$.abilities[0].displayName")
                        .value(agentDTO.getAbilities().get(0).getDisplayName()))
                .andExpect(jsonPath("$.abilities[0].description")
                        .value(agentDTO.getAbilities().get(0).getDescription()))
                .andExpect(jsonPath("$.abilities[0].slot")
                        .value(agentDTO.getAbilities().get(0).getSlot()));

        // garante que chamou o service
        Mockito.verify(valorantAgentService, times(1)).getAgentByUuid(eq(uuid));
    }

}
