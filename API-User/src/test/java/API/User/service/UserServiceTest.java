package API.User.service;

import API.User.exception.UserNotFoundException;
import API.User.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    public void deveDeletarComSucesso(){
        //cenario
        UUID id = UUID.randomUUID();
        when(userRepository.existsById(id))
                .thenReturn(true);
        doNothing().when(userRepository)
                .deleteById(id);

        //execução
        userService.delete(id);

        //validação
        verify(userRepository,times(1)).existsById(id);
        verify(userRepository,times(1)).deleteById(id);
    }


    @Test
    public void deveLancarExcecaoAoDeletarPorNaoEncontrarID(){
        //cenario
        UUID id = UUID.randomUUID();
        when(userRepository.existsById(id))
                .thenReturn(false);

        //execução
        UserNotFoundException actual =
                assertThrows(UserNotFoundException.class, () ->
                        userService.delete(id));

        //validação
        verify(userRepository,times(1)).existsById(id);
        verify(userRepository,times(0)).deleteById(id);

        assertEquals("Usuário não encontrado", actual.getMessage());
    }
}
