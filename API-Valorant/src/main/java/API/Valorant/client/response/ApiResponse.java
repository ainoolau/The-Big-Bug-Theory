package API.Valorant.client.response;

import lombok.Getter;

@Getter
public class ApiResponse<T> { //tipo generico: passa o tipo quando instancia o obj.
    private T data;
}
