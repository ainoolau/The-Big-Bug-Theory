package API.User.service;

import API.User.dto.UserCreateDTO;
import API.User.dto.UserResponseDTO;
import API.User.entity.User;
import API.User.exception.UserCreationException;
import API.User.exception.UserNotFoundException;
import API.User.exception.UserPasswordException;
import API.User.mapper.UserMapper;
import API.User.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UserResponseDTO create(UserCreateDTO dto) {

        // Email já cadastrado
        if (userRepository.existsByEmail(dto.email())) {
            throw new UserCreationException("E-mail já cadastrado");
        }

        // Senha inválida (apesar do @Valid, a task pede exceção personalizada)
        if (dto.password() == null || dto.password().length() < 6) {
            throw new UserPasswordException("A senha deve ter pelo menos 6 caracteres");
        }

        User user = userMapper.toEntity(dto);

        // Criptografa
        String encryptedPassword = passwordEncoder.encode(dto.password());
        user.setPassword(encryptedPassword);

        userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }


    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAll() {
        return userMapper.toResponseDTOList(userRepository.findAll());
    }

    @Transactional(readOnly = true)
    public UserResponseDTO findById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));
        return userMapper.toResponseDTO(user);
    }

    @Transactional
    public UserResponseDTO update(UUID id, UserCreateDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));

        // valida nova senha
        if (dto.password() == null || dto.password().length() < 6) {
            throw new UserPasswordException("A nova senha deve ter pelo menos 6 caracteres");
        }

        user.setName(dto.name());
        user.setEmail(dto.email());

        // Recriptografa
        String encryptedPassword = passwordEncoder.encode(dto.password());
        user.setPassword(encryptedPassword);

        userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

    @Transactional
    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("Usuário não encontrado");
        }
        userRepository.deleteById(id);
    }
}
