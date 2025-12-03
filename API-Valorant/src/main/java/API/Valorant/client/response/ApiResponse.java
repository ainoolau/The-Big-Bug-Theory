package API.Valorant.client.response;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> { //tipo generico: passa o tipo quando instancia o obj.
    private T data;
}
