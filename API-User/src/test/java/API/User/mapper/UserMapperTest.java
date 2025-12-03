package API.User.mapper;

import API.User.dto.UserCreateDTO;
import API.User.dto.UserResponseDTO;
import API.User.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

// Não precisa de @ExtendWith(MockitoExtension.class) pois não há mocks.
class UserMapperTest {

    private UserMapper userMapper;
    private UUID userId = UUID.randomUUID();
    private LocalDateTime now = LocalDateTime.now();
    private LocalDate dateOfBirth = LocalDate.of(2000, 1, 1);

    @BeforeEach
    void setUp() {
        // Setup: Instancia o Mapper diretamente.
        // O Mapper é testado em isolamento, pois não possui dependências injetadas.
        userMapper = new UserMapper();
    }

    @Test
    @DisplayName("1. Mapeamento para Entidade (toEntity)")
    void toEntity_ShouldMapAllFields() {
        //  Cria um DTO de entrada.
        UserCreateDTO dto = new UserCreateDTO("John Doe", "john.doe@email.com", "password", dateOfBirth);

        //  Executa o mapeamento do DTO para a Entidade User.
        User entity = userMapper.toEntity(dto);

        //  Verifica se todos os campos (nome, email, senha, data de nascimento) foram mapeados corretamente.
        assertNotNull(entity);
        assertEquals(dto.name(), entity.getName());
        assertEquals(dto.email(), entity.getEmail());
        assertEquals(dto.password(), entity.getPassword());
        assertEquals(dto.dateOfBirth(), entity.getDateOfBirth());

        // Garante que campos gerados pelo banco (UUID e data de registro) estão nulos/default na Entidade recém-mapeada.
        assertNull(entity.getUuid());
        assertNull(entity.getRegistrationDateTime());
    }

    @Test
    @DisplayName("2. Mapeamento para DTO de Resposta (toResponseDTO)")
    void toResponseDTO_ShouldMapAllFields() {
        //  Cria uma Entidade User completa (simulando que veio do banco de dados).
        User entity = new User(userId, "Jane Doe", "jane.doe@email.com", "pass123", dateOfBirth, now);

        //  Executa o mapeamento da Entidade para o DTO de Resposta.
        UserResponseDTO dto = userMapper.toResponseDTO(entity);

        //  Verifica se os campos públicos (UUID, nome, email, data de registro) foram mapeados.
        assertNotNull(dto);
        assertEquals(entity.getUuid(), dto.id());
        assertEquals(entity.getName(), dto.name());
        assertEquals(entity.getEmail(), dto.email());
        assertEquals(entity.getRegistrationDateTime(), dto.registrationDateTime());

        // Implicitamente, a ausência de 'password' no DTO garante que a senha não foi exposta.
    }

    @Test
    @DisplayName("3. Mapeamento para Lista de DTOs (toResponseDTOList)")
    void toResponseDTOList_ShouldMapAllElements() {

        User user1 = new User(UUID.randomUUID(), "User 1", "user1@mail.com", "pass1", dateOfBirth, now);
        User user2 = new User(UUID.randomUUID(), "User 2", "user2@mail.com", "pass2", dateOfBirth, now);
        List<User> entities = List.of(user1, user2);


        List<UserResponseDTO> dtoList = userMapper.toResponseDTOList(entities);


        assertNotNull(dtoList);
        assertEquals(2, dtoList.size());

        // Verifica o primeiro elemento
        assertEquals(user1.getName(), dtoList.get(0).name());
        assertEquals(user1.getUuid(), dtoList.get(0).id());

        // Verifica o segundo elemento
        assertEquals(user2.getName(), dtoList.get(1).name());
        assertEquals(user2.getUuid(), dtoList.get(1).id());
    }
}