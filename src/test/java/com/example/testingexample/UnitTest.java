package com.example.testingexample;

import com.example.testingexample.model.User;
import com.example.testingexample.repository.UserRepo;
import com.example.testingexample.service.UserService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UnitTest {

    @Mock
    private UserRepo userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void shouldCreateUser() {

        // GIVEN
        User user = new User(null, "Aida");
        User savedUser = new User(1L, "Aida");

        when(userRepository.save(user)).thenReturn(savedUser);

        // WHEN
        User result = userService.create(user);

        // THEN
        assertEquals("Aida", result.getName());
        assertEquals(1L, result.getId());
        verify(userRepository).save(user);
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        when(userRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> userService.getById(1L));
    }
}