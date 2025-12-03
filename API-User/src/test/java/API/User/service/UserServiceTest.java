package API.User.service;

import API.User.dto.UserCreateDTO;
import API.User.dto.UserResponseDTO;
import API.User.dto.UserUpdatePasswordDTO;
import API.User.entity.User;
import API.User.exception.UserCreationException;
import API.User.exception.UserNotFoundException;
import API.User.exception.UserPasswordException;
import API.User.mapper.UserMapper;
import API.User.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Habilita o Mockito para criar e injetar os mocks antes de cada teste.
@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    // Simula a interface de persistência (Banco de Dados).
    @Mock
    private UserRepository userRepository;

    // Simula o componente de mapeamento de DTOs para Entidades.
    @Mock
    private UserMapper userMapper;

    // Injeta os mocks acima na classe real que está sendo testada.
    @InjectMocks
    private UserService userService;

    // Variáveis globais para simular dados de um usuário e DTOs.
    private UUID userId;
    private User user;
    private UserCreateDTO userCreateDTO;
    private UserResponseDTO userResponseDTO;
    private String rawPassword = "old_password";

    // Configuração inicial executada antes de CADA teste (@Test).
    @BeforeEach
    void setUp() {
        userId = UUID.randomUUID();
        // Cria a entidade User mockada
        user = new User(userId, "Test User", "test@example.com", rawPassword, LocalDate.of(1990, 1, 1), LocalDateTime.now());
        // Cria o DTO de criação para simular a requisição de entrada
        userCreateDTO = new UserCreateDTO("New Name", "new.test@example.com", "new_password", LocalDate.of(1991, 2, 2));
        // Cria o DTO de resposta esperado
        userResponseDTO = new UserResponseDTO(userId, user.getName(), user.getEmail(), user.getRegistrationDateTime());
    }

    // TESTES DE CRIAÇÃO

    @Test
    @DisplayName("1. Criação de Usuário (Sucesso)")
    void create_Success() {
        // CENÁRIO: Configura o comportamento dos Mocks.

        // 1. Simula que o e-mail NÃO existe (condição para prosseguir).
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        // 2. Simula o mapeamento do DTO para a Entidade.
        when(userMapper.toEntity(any(UserCreateDTO.class))).thenReturn(user);
        // 3. Simula o salvamento no banco, retornando o usuário (agora com o ID/data preenchidos).
        when(userRepository.save(any(User.class))).thenReturn(user);
        // 4. Simula o mapeamento da Entidade salva para o DTO de Resposta.
        when(userMapper.toResponseDTO(any(User.class))).thenReturn(userResponseDTO);

        // EXECUÇÃO: Chama o método a ser testado.
        UserResponseDTO result = userService.create(userCreateDTO);

        // VALIDAÇÃO: Verifica se o resultado é o esperado.
        assertNotNull(result);
        assertEquals(userResponseDTO.name(), result.name());
        // Verifica se a checagem de e-mail e o salvamento foram chamados.
        verify(userRepository).existsByEmail(userCreateDTO.email());
        verify(userRepository).save(user);
    }

    @Test
    @DisplayName("2. Criação de Usuário (Falha - E-mail já cadastrado)")
    void create_Failure_EmailAlreadyExists() {
        // CENÁRIO: Simula que o e-mail já existe.
        when(userRepository.existsByEmail(anyString())).thenReturn(true);

        // EXECUÇÃO E VALIDAÇÃO DA EXCEÇÃO:
        // Verifica se a exceção UserCreationException é lançada.
        UserCreationException exception = assertThrows(UserCreationException.class, () -> {
            userService.create(userCreateDTO);
        });

        // Verifica se a mensagem de erro está correta (reflite a regra de negócio).
        assertEquals("E-mail já cadastrado", exception.getMessage());
        // Garante que o método save NUNCA foi chamado.
        verify(userRepository, never()).save(any(User.class));
    }

    // TESTES DE BUSCA

    @Test
    @DisplayName("3. Busca por ID (Sucesso)")
    void findById_Success() {
        // Simula que o usuário foi encontrado no banco.
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        // Simula o mapeamento para DTO.
        when(userMapper.toResponseDTO(user)).thenReturn(userResponseDTO);

        // Busca o usuário.
        UserResponseDTO result = userService.findById(userId);

        // Verifica se o resultado não é nulo e se o ID confere.
        assertNotNull(result);
        assertEquals(userId, result.id());
        // Verifica se o método findById foi chamado.
        verify(userRepository).findById(userId);
    }

    @Test
    @DisplayName("4. Busca por ID (Falha - Usuário não encontrado)")
    void findById_Failure_UserNotFound() {
        // Simula que o banco retornou Optional.empty() (usuário não existe).
        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        // Verifica se a exceção UserNotFoundException é lançada.
        UserNotFoundException exception = assertThrows(UserNotFoundException.class, () -> {
            userService.findById(userId);
        });

        // Verifica se a mensagem de erro está correta.
        assertEquals("Usuário não encontrado", exception.getMessage());
    }

    // TESTES DE DELEÇÃO

    @Test
    @DisplayName("5. Deletar Usuário (Sucesso)")
    public void delete_Success(){
        // Simula que o usuário existe para deletar.
        when(userRepository.existsById(userId)).thenReturn(true);
        // Simula a deleção (doNothing para métodos void).
        doNothing().when(userRepository).deleteById(userId);

        // Tenta deletar.
        userService.delete(userId);

        // Verifica se a existência foi checada e a deleção foi chamada 1 vez.
        verify(userRepository,times(1)).existsById(userId);
        verify(userRepository,times(1)).deleteById(userId);
    }


    @Test
    @DisplayName("6. Deletar Usuário (Falha - Usuário não encontrado)")
    public void delete_Failure_UserNotFound(){
        // Simula que o usuário NÃO existe no banco.
        when(userRepository.existsById(userId)).thenReturn(false);

        //  Verifica se a exceção UserNotFoundException é lançada.
        UserNotFoundException actual =
                assertThrows(UserNotFoundException.class, () ->
                        userService.delete(userId));


        verify(userRepository,times(1)).existsById(userId);
        // Garante que a deleção NÃO foi tentada.
        verify(userRepository,times(0)).deleteById(userId);

        assertEquals("Usuário não encontrado", actual.getMessage());
    }

    // TESTES DE ATUALIZAÇÃO DE SENHA

    @Test
    @DisplayName("7. Atualização de Senha (Sucesso)")
    void updatePassword_Success() {

        String newPassword = "new_strong_password";
        UserUpdatePasswordDTO dto = new UserUpdatePasswordDTO(
                rawPassword, // Senha atual CORRETA
                newPassword,
                newPassword // Confirmação CORRETA
        );
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        // Tenta atualizar a senha.
        userService.updatePassword(userId, dto);

        // Verifica se buscou o usuário, salvou e se a senha no objeto User foi alterada.
        verify(userRepository).findById(userId);
        verify(userRepository).save(user);
        assertEquals(newPassword, user.getPassword());
    }

    @Test
    @DisplayName("8. Atualização de Senha (Falha - Senha Atual Incorreta)")
    void updatePassword_Failure_CurrentPasswordIncorrect() {
        // Simula que o usuário foi encontrado.
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        UserUpdatePasswordDTO dto = new UserUpdatePasswordDTO(
                "wrong_password", // Senha atual ERRADA
                "new_password",
                "new_password"
        );

        // Verifica se a exceção de senha incorreta é lançada.
        UserPasswordException exception = assertThrows(UserPasswordException.class, () -> {
            userService.updatePassword(userId, dto);
        });

        assertEquals("Senha atual incorreta.", exception.getMessage());
        // Garante que o salvamento NÃO ocorreu.
        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    @DisplayName("9. Atualização de Senha (Falha - Nova Senha e Confirmação Incompatíveis)")
    void updatePassword_Failure_NewPasswordMismatch() {
        // Simula que o usuário foi encontrado.
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        UserUpdatePasswordDTO dto = new UserUpdatePasswordDTO(
                rawPassword,
                "new_password_1",
                "new_password_2" // Confirmação DIFERENTE
        );

        // Verifica se a exceção de senhas que não coincidem é lançada.
        UserPasswordException exception = assertThrows(UserPasswordException.class, () -> {
            userService.updatePassword(userId, dto);
        });

        assertEquals("A nova senha e a confirmação de senha não coincidem.", exception.getMessage());
        // Garante que o salvamento NÃO ocorreu.
        verify(userRepository, never()).save(any(User.class));
    }
}