package ru.Maria.Nau_Java.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.Maria.Nau_Java.entity.Role;
import ru.Maria.Nau_Java.entity.User;
import ru.Maria.Nau_Java.repository.UserRepository;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    @Test
    void addUser_whenUserNotExists() {
        String login = "masha";
        String password = "123";

        when(userRepository.findByLogin(login)).thenReturn(Optional.empty());
        when(passwordEncoder.encode(password)).thenReturn("encoded123");

        User savedUser = new User();
        savedUser.setLogin(login);
        savedUser.setPassword("encoded123");
        savedUser.setRole(Role.USER);

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = userService.addUser(login, password);

        assertEquals("masha", result.getLogin());
        assertEquals("encoded123", result.getPassword());
        assertEquals(Role.USER, result.getRole());

        verify(userRepository).save(any(User.class));
    }

    @Test
    void addUser_whenUserAlreadyExists() {
        String login = "mashka";

        when(userRepository.findByLogin(login))
                .thenReturn(Optional.of(new User()));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.addUser(login, "123")
        );

        assertEquals("User exists", exception.getMessage());

        verify(userRepository, never()).save(any());
    }

    @Test
    void getUserByLogin_whenExists() {
        String login = "masha";

        User user = new User();
        user.setLogin(login);

        when(userRepository.findByLogin(login))
                .thenReturn(Optional.of(user));

        User result = userService.getUserByLogin(login);

        assertEquals("masha", result.getLogin());
    }

    @Test
    void getUserByLogin_whenNotFound() {
        String login = "masha";

        when(userRepository.findByLogin(login))
                .thenReturn(Optional.empty());

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> userService.getUserByLogin(login)
        );

        assertEquals("Пользователь не найден", exception.getMessage());
    }
}