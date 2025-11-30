package API.Valorant.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // erros 4xx
    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<String> handleClientErrors(HttpClientErrorException ex) {
        return ResponseEntity
                .status(ex.getStatusCode())
                .body("Erro ao buscar dados na API do Valorant: " + ex.getMessage());
    }

    // erros 5xx
    @ExceptionHandler(HttpServerErrorException.class)
    public ResponseEntity<String> handleServerErrors(HttpServerErrorException ex) {
        return ResponseEntity
                .status(ex.getStatusCode())
                .body("A API do Valorant retornou um erro interno: " + ex.getMessage());
    }

    // erros gerais
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneralErrors(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("Erro inesperado: " + ex.getMessage());
    }
}
