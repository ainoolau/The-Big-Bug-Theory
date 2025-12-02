package API.User.dto;

public record UserUpdatePasswordDTO(
        String currentPassword,
        String newPassword,
        String confirmPassword
){}
