package API.Valorant.service;

import API.Valorant.client.ValorantClient;
import API.Valorant.client.response.AgentResponse;
import API.Valorant.dto.AgentDTO;
import API.Valorant.mapper.AgentDTOMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ValorantAgentServiceTest {

    @Mock
    private ValorantClient valorantClient;

    @InjectMocks
    private ValorantAgentService valorantAgentService;

    @Test
    void getAllAgents_deveRetornarListaDeAgentDTO() {
        // given
        AgentResponse agentResponse1 = new AgentResponse();
        AgentResponse agentResponse2 = new AgentResponse();
        List<AgentResponse> responseList = Arrays.asList(agentResponse1, agentResponse2);

        when(valorantClient.getAllAgents()).thenReturn(responseList);

        AgentDTO agentDTO1 = new AgentDTO();
        AgentDTO agentDTO2 = new AgentDTO();

        // mock estático do mapper
        try (MockedStatic<AgentDTOMapper> mapperMock = Mockito.mockStatic(AgentDTOMapper.class)) {
            mapperMock.when(() -> AgentDTOMapper.map(agentResponse1)).thenReturn(agentDTO1);
            mapperMock.when(() -> AgentDTOMapper.map(agentResponse2)).thenReturn(agentDTO2);

            // when
            List<AgentDTO> result = valorantAgentService.getAllAgents();

            // then
            assertNotNull(result);
            assertEquals(2, result.size());
            assertSame(agentDTO1, result.get(0));
            assertSame(agentDTO2, result.get(1));

            verify(valorantClient, times(1)).getAllAgents();
            mapperMock.verify(() -> AgentDTOMapper.map(agentResponse1), times(1));
            mapperMock.verify(() -> AgentDTOMapper.map(agentResponse2), times(1));
        }
    }

    @Test
    void getAgentByUuid_deveRetornarAgentDTO() {
        // given
        String uuid = "algum-uuid";
        AgentResponse agentResponse = new AgentResponse();
        AgentDTO agentDTO = new AgentDTO();

        when(valorantClient.getAgentByUuid(uuid)).thenReturn(agentResponse);

        try (MockedStatic<AgentDTOMapper> mapperMock = Mockito.mockStatic(AgentDTOMapper.class)) {
            mapperMock.when(() -> AgentDTOMapper.map(agentResponse)).thenReturn(agentDTO);

            // when
            AgentDTO result = valorantAgentService.getAgentByUuid(uuid);

            // then
            assertNotNull(result);
            assertSame(agentDTO, result);

            verify(valorantClient, times(1)).getAgentByUuid(uuid);
            mapperMock.verify(() -> AgentDTOMapper.map(agentResponse), times(1));
        }
    }
}
