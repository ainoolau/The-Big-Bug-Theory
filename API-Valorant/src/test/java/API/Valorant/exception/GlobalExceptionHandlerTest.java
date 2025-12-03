package API.Valorant.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    @DisplayName("handleClientErrors deve retornar o status do HttpClientErrorException e mensagem formatada")
    void handleClientErrors_deveRetornarStatusEBodyCorretos() {
        // given
        HttpClientErrorException ex = new HttpClientErrorException(
                HttpStatus.NOT_FOUND,
                "Not Found",
                HttpHeaders.EMPTY,
                new byte[0],
                StandardCharsets.UTF_8
        );

        // when
        ResponseEntity<String> response = handler.handleClientErrors(ex);

        // then
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().startsWith("Erro ao buscar dados na API do Valorant: "));
        assertTrue(response.getBody().contains(ex.getMessage()));
    }

    @Test
    @DisplayName("handleServerErrors deve retornar o status do HttpServerErrorException e mensagem formatada")
    void handleServerErrors_deveRetornarStatusEBodyCorretos() {
        // given
        HttpServerErrorException ex = new HttpServerErrorException(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Internal Server Error",
                HttpHeaders.EMPTY,
                new byte[0],
                StandardCharsets.UTF_8
        );

        // when
        ResponseEntity<String> response = handler.handleServerErrors(ex);

        // then
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().startsWith("A API do Valorant retornou um erro interno: "));
        assertTrue(response.getBody().contains(ex.getMessage()));
    }

    @Test
    @DisplayName("handleGeneralErrors deve retornar 500 e mensagem genérica com o texto da exceção")
    void handleGeneralErrors_deveRetornar500EBodyCorreto() {
        // given
        Exception ex = new RuntimeException("Algo deu muito errado");

        // when
        ResponseEntity<String> response = handler.handleGeneralErrors(ex);

        // then
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().startsWith("Erro inesperado: "));
        assertTrue(response.getBody().contains("Algo deu muito errado"));
    }
}

