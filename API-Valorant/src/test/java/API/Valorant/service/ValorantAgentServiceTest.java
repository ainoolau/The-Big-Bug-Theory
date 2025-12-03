package API.Valorant.service;

import API.Valorant.client.ValorantClient;
import API.Valorant.client.response.AgentResponse;
import API.Valorant.dto.AgentDTO;
import API.Valorant.mapper.AgentDTOMapper;
import API.Valorant.stub.dto.AgentDTOStub;
import API.Valorant.stub.response.AgentResponseStub;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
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
        AgentResponse agentResponse = AgentResponseStub.create();
        List<AgentResponse> responseList = Collections.singletonList(agentResponse);

        when(valorantClient.getAllAgents()).thenReturn(responseList);

        AgentDTO agentDTO1 = AgentDTOStub.create();

        // mock estático do mapper
        try (MockedStatic<AgentDTOMapper> mapperMock = Mockito.mockStatic(AgentDTOMapper.class)) {
            mapperMock.when(() -> AgentDTOMapper.map(agentResponse)).thenReturn(agentDTO1);

            // when
            List<AgentDTO> result = valorantAgentService.getAllAgents();

            // then
            assertNotNull(result);
            assertEquals(1, result.size());
            assertSame(agentDTO1, result.get(0));

            verify(valorantClient, times(1)).getAllAgents();
            mapperMock.verify(() -> AgentDTOMapper.map(agentResponse), times(1));
        }
    }

    @Test
    void getAgentByUuid_deveRetornarAgentDTO() {
        // given
        String uuid = "algum-uuid";
        AgentResponse agentResponse = AgentResponseStub.create();
        AgentDTO agentDTO = AgentDTOStub.create();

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
