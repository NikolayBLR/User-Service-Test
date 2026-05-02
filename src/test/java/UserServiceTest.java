import org.example.dto.RequestUser;
import org.example.dto.ResponseUser;
import org.example.entity.User;
import org.example.mapper.UserMapperDTO;
import org.example.repository.UserRepository;
import org.example.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {
    @Mock
    private UserMapperDTO userMapperDTO;
    @Mock
    private UserRepository userRepository;
    @InjectMocks
    private UserService userService;

    @Test
    public void givenUserResponse_whenSave_thenUserRequest() {

        User user = new User();
        ResponseUser responseUser = new ResponseUser("Nikolay", "email", 25);
        RequestUser given = new RequestUser("Nikolay");

        when(userMapperDTO.UserMapResponse(responseUser)).thenReturn(user);
        when(userRepository.saveUser(user)).thenReturn(user);
        when(userMapperDTO.UserMapRequest(user)).thenReturn(given);

        RequestUser result = userService.saveUser(responseUser);

        assertEquals(given, result);

        verify(userMapperDTO).UserMapResponse(any());
        verify(userRepository).saveUser(any());
        verify(userMapperDTO).UserMapRequest(any());
    }

    @Test
    public void givenUser_whenGet_thenUserRequest() {

        User user = new User();
        RequestUser requestUser = new RequestUser("Nikolay");

        when(userRepository.getUser(1)).thenReturn(user);
        when(userMapperDTO.UserMapRequest(user)).thenReturn(requestUser);

        RequestUser result = userService.getUser(1);

        assertEquals(requestUser, result);

        verify(userRepository).getUser(1);
        verify(userMapperDTO).UserMapRequest(any());

    }

    @Test
    public void givenUser_whenDelete_thenUserRequest() {

        User user = new User();
        RequestUser requestUser = new RequestUser("Nikolay");

        when(userRepository.deleteUser(1)).thenReturn(user);
        when(userMapperDTO.UserMapRequest(user)).thenReturn(requestUser);

        RequestUser result = userService.deleteUser(1);

        assertEquals(requestUser, result);

        verify(userRepository).deleteUser(1);
        verify(userMapperDTO).UserMapRequest(any());
    }

    @Test
    public void givenResponseUser_whenUpdate_thenUserRequest() {
        ResponseUser responseUser = new ResponseUser("Nikolay", "email", 25);
        User user = new User();
        RequestUser requestUser = new RequestUser("Nikolay");

        when(userMapperDTO.UserMapResponse(responseUser)).thenReturn(user);
        when(userRepository.updateUser(1, user)).thenReturn(user);
        when(userMapperDTO.UserMapRequest(user)).thenReturn(requestUser);

        RequestUser result = userService.updateUser(1, responseUser);

        assertEquals(requestUser, result);

        verify(userMapperDTO).UserMapResponse(any());
        verify(userRepository).updateUser(any(), any());
        verify(userMapperDTO).UserMapRequest(any());

    }


}
