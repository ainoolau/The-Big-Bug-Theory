package API.User.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate; // Import necessário

public record UserCreateDTO(

        @NotBlank(message = "O nome é obrigatório")
        @Size(max = 100, message = "O nome não pode exceder 100 caracteres")
        String name,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "O e-mail deve ser válido")
        @Size(max = 100, message = "O e-mail não pode exceder 100 caracteres")
        String email,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, max = 25, message = "A senha deve ter entre 6 e 25 caracteres")
        String password,

        @NotNull(message = "A data de nascimento é obrigatória")
        @Past(message = "A data de nascimento deve ser uma data no passado")
        LocalDate dateOfBirth
){}