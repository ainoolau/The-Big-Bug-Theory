package API.User.exception;

//para erros relacionados à senha do usuário
public class UserPasswordException extends RuntimeException {
    public UserPasswordException(String message) {
        super(message);
    }
}
