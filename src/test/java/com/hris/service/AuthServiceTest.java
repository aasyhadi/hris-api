package com.hris.service;

import com.hris.dto.LoginRequest;
import com.hris.dto.AuthResponse;
import com.hris.entity.Role;
import com.hris.entity.User;
import com.hris.repository.UserRepository;
import com.hris.security.JwtService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private UserRepository userRepository;

    @Mock
    private JwtService jwtService;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private AuthService authService;

    @Test
    void shouldLoginSuccessfully() {

        LoginRequest request = new LoginRequest();
        request.setEmail("admin@hris.com");
        request.setPassword("123456");

        User user = new User();
        user.setId(1L);
        user.setEmail("admin@hris.com");
        user.setRole(Role.ADMIN);

        when(userRepository.findByEmail(
                "admin@hris.com"))
                .thenReturn(Optional.of(user));

        when(jwtService.generateAccessToken(user))
                .thenReturn("access-token");

        when(jwtService.generateRefreshToken(user))
                .thenReturn("refresh-token");

        AuthResponse response =
                authService.login(request);

        assertNotNull(response);

        assertEquals(
                "access-token",
                response.getAccessToken());

        assertEquals(
                "refresh-token",
                response.getRefreshToken());

        assertEquals(
                "admin@hris.com",
                response.getEmail());

        verify(userRepository)
                .findByEmail("admin@hris.com");
    }
}