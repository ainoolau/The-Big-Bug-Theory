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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    // cria um novo usuário com validações básicas
    @Transactional
    public UserResponseDTO create(UserCreateDTO dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new UserCreationException("E-mail já cadastrado");
        }


        User user = userMapper.toEntity(dto);

        userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

    // lista todos os usuários cadastrados
    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAll() {
        return userMapper.toResponseDTOList(userRepository.findAll());
    }

    // busca um usuário pelo ID
    @Transactional(readOnly = true)
    public UserResponseDTO findById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));
        return userMapper.toResponseDTO(user);
    }

    // atualiza os dados de um usuário
    @Transactional
    public UserResponseDTO update(UUID id, UserCreateDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));

        user.setName(dto.name());
        user.setEmail(dto.email());
        user.setDateOfBirth(dto.dateOfBirth());

        // Salva a nova senha como texto simples (raw password)
        user.setPassword(dto.password());

        userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

    // remove um usuário pelo ID
    @Transactional
    public void delete(UUID id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("Usuário não encontrado");
        }
        userRepository.deleteById(id);
    }

    @Transactional
    public void updatePassword(UUID id, UserUpdatePasswordDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado"));

        if (!user.getPassword().equals(dto.currentPassword())) {
            throw new UserPasswordException("Senha atual incorreta.");
        }

        if (!dto.newPassword().equals(dto.confirmPassword())) {
            throw new UserPasswordException("A nova senha e a confirmação de senha não coincidem.");
        }

        // Salva a nova senha como texto simples (raw password)
        user.setPassword(dto.newPassword());

        userRepository.save(user);
    }
}