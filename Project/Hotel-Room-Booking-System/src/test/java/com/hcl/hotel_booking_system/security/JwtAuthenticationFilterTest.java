
package com.hcl.hotel_booking_system.security;

import com.hcl.hotel_booking_system.entity.AppUser;
import com.hcl.hotel_booking_system.enums.Role;
import com.hcl.hotel_booking_system.repository.AppUserRepository;

import jakarta.servlet.FilterChain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JwtAuthenticationFilterTest {

    @Mock
    private JwtService jwtService;

    @Mock
    private AppUserRepository userRepository;

    @Mock
    private FilterChain filterChain;

    @InjectMocks
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @BeforeEach
    void setUp() {
        SecurityContextHolder.clearContext();
    }

    // Test 1: Request without a token
    @Test
    void shouldContinueWhenTokenIsMissing() throws Exception {

        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();

        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        verify(filterChain, times(1))
                .doFilter(request, response);
    }

    // Test 2: Valid token should authenticate the user
    @Test
    void shouldAuthenticateUserWhenTokenIsValid() throws Exception {

        String token = "valid-token";
        String email = "guest@gmail.com";

        AppUser user = new AppUser();
        user.setEmail(email);
        user.setRole(Role.GUEST);

        when(jwtService.extractEmail(token)).thenReturn(email);
        when(userRepository.findByEmail(email))
                .thenReturn(Optional.of(user));
        when(jwtService.isTokenValid(token, user)).thenReturn(true);

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer " + token);

        MockHttpServletResponse response = new MockHttpServletResponse();

        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        assertNotNull(authentication);
        assertEquals(email, authentication.getName());
        assertTrue(
                authentication.getAuthorities().stream()
                        .anyMatch(authority ->
                                authority.getAuthority().equals("ROLE_GUEST"))
        );

        verify(filterChain, times(1))
                .doFilter(request, response);
    }

    // Test 3: Invalid token should not authenticate the user
    @Test
    void shouldClearSecurityContextWhenTokenIsInvalid() throws Exception {

        String token = "invalid-token";

        when(jwtService.extractEmail(token))
                .thenThrow(new IllegalArgumentException("Invalid token"));

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer " + token);

        MockHttpServletResponse response = new MockHttpServletResponse();

        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        verify(filterChain, times(1))
                .doFilter(request, response);
    }

    // Test 4: User not found in database
    @Test
    void shouldNotAuthenticateWhenUserIsNotFound() throws Exception {

        String token = "valid-token";
        String email = "unknown@gmail.com";

        when(jwtService.extractEmail(token)).thenReturn(email);
        when(userRepository.findByEmail(email))
                .thenReturn(Optional.empty());

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer " + token);

        MockHttpServletResponse response = new MockHttpServletResponse();

        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        verify(jwtService, never()).isTokenValid(anyString(), any());

        verify(filterChain, times(1))
                .doFilter(request, response);
    }

    // Test 5: Token extracted but fails validation
    @Test
    void shouldNotAuthenticateWhenTokenValidationFails() throws Exception {

        String token = "expired-token";
        String email = "guest@gmail.com";

        AppUser user = new AppUser();
        user.setEmail(email);
        user.setRole(Role.GUEST);

        when(jwtService.extractEmail(token)).thenReturn(email);
        when(userRepository.findByEmail(email))
                .thenReturn(Optional.of(user));
        when(jwtService.isTokenValid(token, user)).thenReturn(false);

        MockHttpServletRequest request = new MockHttpServletRequest();
        request.addHeader("Authorization", "Bearer " + token);

        MockHttpServletResponse response = new MockHttpServletResponse();

        jwtAuthenticationFilter.doFilter(request, response, filterChain);

        assertNull(
                SecurityContextHolder.getContext().getAuthentication()
        );

        verify(filterChain, times(1))
                .doFilter(request, response);
    }
}
