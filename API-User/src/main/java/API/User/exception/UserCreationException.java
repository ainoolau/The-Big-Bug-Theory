package API.User.exception;

//para erros ao criar um usuário
public class UserCreationException extends RuntimeException {
    public UserCreationException(String message) {
        super(message);
    }
}
