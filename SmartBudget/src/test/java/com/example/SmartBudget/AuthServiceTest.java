package com.example.SmartBudget;

import com.example.SmartBudget.auth.AuthService;
import com.example.SmartBudget.auth.RegisterRequest;
import com.example.SmartBudget.auth.RegisterResponse;
import com.example.SmartBudget.user.AppUser;
import com.example.SmartBudget.user.AppUserRepository;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class AuthServiceTest {
    private final AppUserRepository userRepository = mock(AppUserRepository.class);
    private final PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);

    private final AuthService authService = new AuthService(userRepository, passwordEncoder);

    @Test
    @DisplayName("Rejestracja uzytkownika")
    void shouldRegisterUser() {
        RegisterRequest request = new RegisterRequest(
                "Test@Example.pl",
                "password12!",
                "Kamil"
        );
        when(userRepository.existsByEmail("test@example.pl")).thenReturn(false);
        when(passwordEncoder.encode("password12!")).thenReturn("hashed-password");
        when(userRepository.save(any(AppUser.class))).thenAnswer(invocation -> invocation.getArgument(0));

        RegisterResponse response = authService.register(request);

        assertThat(response.email()).isEqualTo("test@example.pl");
        assertThat(response.firstName()).isEqualTo("Kamil");

        verify(userRepository).save(any(AppUser.class));
        verify(passwordEncoder).encode("password12!");
    }
    @Test
    @DisplayName("Błąd rejestracji - email istnieje")
    void shouldNotRegisterUserWhenEmailAlreadyExists() {
        RegisterRequest request = new RegisterRequest(
                "test@example.com",
                "password12!",
                "Kamil"
        );

        when(userRepository.existsByEmail("test@example.com")).thenReturn(true);

        assertThatThrownBy(() -> authService.register(request))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Email already exists");

        verify(userRepository, never()).save(any());
        verify(passwordEncoder, never()).encode(any());
    }

}
