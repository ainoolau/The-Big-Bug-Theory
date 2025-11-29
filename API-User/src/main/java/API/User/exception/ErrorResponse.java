package API.User.exception;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {

    private LocalDateTime timestamp;
    private int status;
    private String message;
    private String path;
    private Set<String> errors;

    public ErrorResponse(String message, HttpServletRequest request, int status) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.message = message;
        this.path = request.getRequestURI();
    }

    public ErrorResponse(String message, HttpServletRequest request, int status, BindingResult result) {
        this.timestamp = LocalDateTime.now();
        this.status = status;
        this.message = message;
        this.path = request.getRequestURI();
        this.errors = extractErrors(result);
    }

    private Set<String> extractErrors(BindingResult result){
        this.errors = new HashSet<>();

        for(FieldError fieldError :result.getFieldErrors()){
            errors.add(fieldError.getDefaultMessage());
        }

        return errors;
    }
}
