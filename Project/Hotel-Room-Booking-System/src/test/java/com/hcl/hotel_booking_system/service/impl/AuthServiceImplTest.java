
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.LoginRequest;
import com.hcl.hotel_booking_system.dto.request.RegisterRequest;
import com.hcl.hotel_booking_system.dto.response.AuthResponse;
import com.hcl.hotel_booking_system.entity.AppUser;
import com.hcl.hotel_booking_system.enums.Role;
import com.hcl.hotel_booking_system.repository.AppUserRepository;
import com.hcl.hotel_booking_system.security.JwtService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private AppUserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthServiceImpl authService;

    // 1. Successful registration
    @Test
    void register_shouldCreateGuestAndReturnAuthResponse() {

        RegisterRequest request = new RegisterRequest(
                "  John Smith  ",
                "  JOHN@GMAIL.COM  ",
                "password123"
        );

        AppUser savedUser = mock(AppUser.class);

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("password123"))
                .thenReturn("encodedPassword");

        when(userRepository.save(any(AppUser.class)))
                .thenReturn(savedUser);

        when(jwtService.generateToken(savedUser))
                .thenReturn("jwt-token");

        when(savedUser.getId()).thenReturn(1L);
        when(savedUser.getFullName()).thenReturn("John Smith");
        when(savedUser.getEmail()).thenReturn("john@gmail.com");
        when(savedUser.getRole()).thenReturn(Role.GUEST);

        AuthResponse response = authService.register(request);

        ArgumentCaptor<AppUser> captor =
                ArgumentCaptor.forClass(AppUser.class);

        verify(userRepository).save(captor.capture());

        AppUser userToSave = captor.getValue();

        assertEquals("John Smith", userToSave.getFullName());
        assertEquals("john@gmail.com", userToSave.getEmail());
        assertEquals("encodedPassword", userToSave.getPassword());
        assertEquals(Role.GUEST, userToSave.getRole());

        assertEquals("jwt-token", response.token());
        assertEquals("Bearer", response.tokenType());
        assertEquals(86400000L, response.expiresIn());
        assertEquals(1L, response.userId());
        assertEquals("John Smith", response.fullName());
        assertEquals("john@gmail.com", response.email());
        assertEquals("GUEST", response.role());

        verify(passwordEncoder).encode("password123");
        verify(jwtService).generateToken(savedUser);
    }

    // 2. Registration with an existing email
    @Test
    void register_shouldThrowExceptionWhenEmailAlreadyExists() {

        RegisterRequest request = new RegisterRequest(
                "John Smith",
                "john@gmail.com",
                "password123"
        );

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(true);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> authService.register(request)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(userRepository, never()).save(any(AppUser.class));
        verify(passwordEncoder, never()).encode(any());
        verify(jwtService, never()).generateToken(any(AppUser.class));
    }

    // 3. Successful login
    @Test
    void login_shouldReturnAuthResponseForValidCredentials() {

        LoginRequest request = new LoginRequest(
                "  JOHN@GMAIL.COM  ",
                "password123"
        );

        AppUser user = mock(AppUser.class);

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        when(user.getPassword()).thenReturn("encodedPassword");

        when(passwordEncoder.matches(
                "password123", "encodedPassword"))
                .thenReturn(true);

        when(jwtService.generateToken(user))
                .thenReturn("jwt-token");

        when(user.getId()).thenReturn(1L);
        when(user.getFullName()).thenReturn("John Smith");
        when(user.getEmail()).thenReturn("john@gmail.com");
        when(user.getRole()).thenReturn(Role.GUEST);

        AuthResponse response = authService.login(request);

        assertEquals("jwt-token", response.token());
        assertEquals("Bearer", response.tokenType());
        assertEquals(1L, response.userId());
        assertEquals("John Smith", response.fullName());
        assertEquals("john@gmail.com", response.email());
        assertEquals("GUEST", response.role());

        verify(passwordEncoder).matches(
                "password123", "encodedPassword");

        verify(jwtService).generateToken(user);
    }

    // 4. Login with an email that does not exist
    @Test
    void login_shouldThrowExceptionWhenEmailDoesNotExist() {

        LoginRequest request = new LoginRequest(
                "unknown@gmail.com",
                "password123"
        );

        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> authService.login(request)
        );

        assertEquals(HttpStatus.UNAUTHORIZED,
                exception.getStatusCode());

        verify(passwordEncoder, never()).matches(any(), any());
        verify(jwtService, never()).generateToken(any(AppUser.class));
    }

    // 5. Login with an incorrect password
    @Test
    void login_shouldThrowExceptionWhenPasswordIsIncorrect() {

        LoginRequest request = new LoginRequest(
                "john@gmail.com",
                "wrongPassword"
        );

        AppUser user = mock(AppUser.class);

        when(userRepository.findByEmail("john@gmail.com"))
                .thenReturn(Optional.of(user));

        when(user.getPassword()).thenReturn("encodedPassword");

        when(passwordEncoder.matches(
                "wrongPassword", "encodedPassword"))
                .thenReturn(false);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> authService.login(request)
        );

        assertEquals(HttpStatus.UNAUTHORIZED,
                exception.getStatusCode());

        verify(jwtService, never()).generateToken(any(AppUser.class));
    }
}
