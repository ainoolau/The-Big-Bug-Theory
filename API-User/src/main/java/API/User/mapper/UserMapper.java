package API.User.mapper;

import API.User.dto.UserCreateDTO;
import API.User.dto.UserResponseDTO;
import API.User.entity.User;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;



@Component
public class UserMapper {


    public User toEntity(UserCreateDTO dto) {
        return User.builder()
                .name(dto.name())
                .email(dto.email())
                .password(dto.password())
                .dateOfBirth(dto.dateOfBirth())
                .build();
    }

    public UserResponseDTO toResponseDTO(User entity) {
        return new UserResponseDTO(
                entity.getUuid(),
                entity.getName(),
                entity.getEmail(),
                entity.getRegistrationDateTime()
        );
    }

    public List<UserResponseDTO> toResponseDTOList(List<User> entities) {
        return entities.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}