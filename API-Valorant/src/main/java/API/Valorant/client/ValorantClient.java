package API.Valorant.client;

import API.Valorant.client.response.AgentResponse;
import API.Valorant.client.response.ApiResponse;
import API.Valorant.client.response.WeaponResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component //faz com que o Spring permita que a classe seja instanciada, gerenciada e injetada automaticamente
public class ValorantClient {

    private final RestTemplate restTemplate;

    @Value("${valorant.api.url.base}")
    private String baseUrl;

    // instanciando o RestTemplate no construtor da classe
    public ValorantClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<AgentResponse> getAllAgents() {
        String url = baseUrl + "/v1/agents";

        ResponseEntity<ApiResponse<List<AgentResponse>>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<ApiResponse<List<AgentResponse>>>() {
                        }
                );

        ApiResponse<List<AgentResponse>> apiResponse = response.getBody();
        return apiResponse.getData();
    }

    public AgentResponse getAgentByUuid(String uuid) {
        String url = baseUrl + "/v1/agents/" + uuid;

        ResponseEntity<ApiResponse<AgentResponse>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<ApiResponse<AgentResponse>>() {
                        }
                );

        ApiResponse<AgentResponse> apiResponse = response.getBody();
        return apiResponse != null ? apiResponse.getData() : null;
    }

    public List<WeaponResponse> getAllWeapons() {
        String url = baseUrl + "/v1/weapons";

        ResponseEntity<ApiResponse<List<WeaponResponse>>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<ApiResponse<List<WeaponResponse>>>() {
                        }
                );

        ApiResponse<List<WeaponResponse>> apiResponse = response.getBody();
        return apiResponse.getData();
    }

    public WeaponResponse getWeaponByUuid(String uuid) {
        String url = baseUrl + "/v1/weapons/" + uuid;

        ResponseEntity<ApiResponse<WeaponResponse>> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        new ParameterizedTypeReference<ApiResponse<WeaponResponse>>() {
                        }
                );

        ApiResponse<WeaponResponse> apiResponse = response.getBody();
        return apiResponse != null ? apiResponse.getData() : null;
    }

}
