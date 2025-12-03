package API.User.exception;

import API.User.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// Habilita o Mockito para injetar dependências e criar mocks.
@ExtendWith(MockitoExtension.class)
class ApiExceptionHandlerTest {

    // A classe real que contém a lógica de tratamento de exceções.
    @InjectMocks
    private ApiExceptionHandler handler;

    // Simula a requisição HTTP (necessário para preencher o campo 'path' do ErrorResponse).
    @Mock
    private HttpServletRequest request;

    @BeforeEach
    void setUp() {
        // Setup: Configura o URI da requisição para ser usado no corpo da resposta de erro.
        when(request.getRequestURI()).thenReturn("/api/users/123");
    }

    @Test
    @DisplayName("1. Exceção de Validação (MethodArgumentNotValidException)")
    void handleValidation_ShouldReturnBadRequestWithErrors() {
        // Cenário que simula a falha de Bean Validation (campos inválidos).
        BindingResult bindingResult = mock(BindingResult.class);

        // Cria os erros de campo simulados.
        FieldError fieldError1 = new FieldError("dto", "name", "O nome é obrigatório");
        FieldError fieldError2 = new FieldError("dto", "email", "O e-mail deve ser válido");

        // Simula que o BindingResult retorna a lista de erros.
        when(bindingResult.getFieldErrors()).thenReturn(List.of(fieldError1, fieldError2));

        // Cria a exceção real que o Spring lançaria.
        MethodArgumentNotValidException ex = new MethodArgumentNotValidException(null, bindingResult);

        // Chama o método do Handler para tratar a exceção.
        ResponseEntity<ErrorResponse> response = handler.handleValidation(ex, request);

        // Verifica se o status HTTP e o corpo da resposta estão corretos.
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        ErrorResponse body = response.getBody();
        assertEquals(HttpStatus.BAD_REQUEST.value(), body.getStatus());

        // Verifica a mensagem padrão e, crucialmente, se os 2 erros de validação foram extraídos.
        assertEquals("Erro de validação nos campos da requisição.", body.getMessage());
        assertEquals(2, body.getErrors().size());
    }

    @Test
    @DisplayName("2. UserNotFoundException (HTTP 404)")
    void handleNotFound_ShouldReturnNotFound() {
        // Cria a exceção lançada quando um recurso não é encontrado no UserService.
        UserNotFoundException ex = new UserNotFoundException("Usuário não encontrado.");

        // Chama o método do Handler.
        ResponseEntity<ErrorResponse> response = handler.handleNotFound(ex, request);

        // Verifica se o status é 404 NOT FOUND e se a mensagem da exceção foi repassada.
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND.value(), response.getBody().getStatus());
        assertEquals("Usuário não encontrado.", response.getBody().getMessage());
        assertEquals("/api/users/123", response.getBody().getPath());
    }

    @Test
    @DisplayName("3. UserCreationException (HTTP 400)")
    void handleCreation_ShouldReturnBadRequest() {
        // Cria a exceção de regra de negócio (e-mail já cadastrado).
        UserCreationException ex = new UserCreationException("E-mail já cadastrado");

        // Chama o método do Handler.
        ResponseEntity<ErrorResponse> response = handler.handleCreation(ex, request);

        // Verifica se o status é 400 BAD REQUEST e se a mensagem confere.
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals("E-mail já cadastrado", response.getBody().getMessage());
    }

    @Test
    @DisplayName("4. UserPasswordException (HTTP 400)")
    void handlePasswordException_ShouldReturnBadRequest() {
        // Cria a exceção de regra de negócio de senha (senha incorreta/mismatch).
        UserPasswordException ex = new UserPasswordException("Senha atual incorreta.");

        // Chama o método do Handler.
        ResponseEntity<ErrorResponse> response = handler.handlePasswordException(ex, request);

        // Verifica se o status é 400 BAD REQUEST e se a mensagem confere.
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getBody().getStatus());
        assertEquals("Senha atual incorreta.", response.getBody().getMessage());
    }
}