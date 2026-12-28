
package com.hcl.hotel_booking_system.security;

import com.hcl.hotel_booking_system.repository.AppUserRepository;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.test.context.support.WithMockUser;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Load only our test controller, not the actual application controllers.
@WebMvcTest(controllers = SecurityConfigTest.TestController.class)
@Import({
        SecurityConfig.class,
        SecurityConfigTest.TestController.class
})
class SecurityConfigTest {

    @Autowired
    private MockMvc mockMvc;

    // Dependencies required by the actual JWT filter.
    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private AppUserRepository appUserRepository;

    @RestController
    static class TestController {

        @GetMapping("/api/v1/auth/test")
        public String publicAuth() {
            return "Public Auth";
        }

        @GetMapping("/actuator/health")
        public String health() {
            return "UP";
        }

        @GetMapping("/api/v1/room-types/test")
        public String roomTypes() {
            return "Room Types";
        }

        @GetMapping("/api/v1/guests/test")
        public String guests() {
            return "Guests";
        }

        @GetMapping("/api/v1/reservations/test")
        public String reservations() {
            return "Reservations";
        }

        @GetMapping("/api/v1/private/test")
        public String privateEndpoint() {
            return "Private";
        }
    }

    // 1. Unauthenticated user cannot access admin endpoint.
    @Test
    void unauthenticatedUserShouldReceive401() throws Exception {

        mockMvc.perform(get("/api/v1/room-types/test"))
                .andExpect(status().isUnauthorized());
    }

    // 2. GUEST cannot access admin endpoint.
    @Test
    @WithMockUser(roles = "GUEST")
    void guestShouldReceive403ForAdminEndpoint() throws Exception {

        mockMvc.perform(get("/api/v1/room-types/test"))
                .andExpect(status().isForbidden());
    }

    // 3. FRONT_DESK cannot access admin endpoint.
    @Test
    @WithMockUser(roles = "FRONT_DESK")
    void frontDeskShouldReceive403ForAdminEndpoint() throws Exception {

        mockMvc.perform(get("/api/v1/room-types/test"))
                .andExpect(status().isForbidden());
    }

    // 4. ADMIN can access admin endpoint.
    @Test
    @WithMockUser(roles = "ADMIN")
    void adminShouldAccessAdminEndpoint() throws Exception {

        mockMvc.perform(get("/api/v1/room-types/test"))
                .andExpect(status().isOk());
    }

    // 5. FRONT_DESK can access guest endpoint.
    @Test
    @WithMockUser(roles = "FRONT_DESK")
    void frontDeskShouldAccessGuestEndpoint() throws Exception {

        mockMvc.perform(get("/api/v1/guests/test"))
                .andExpect(status().isOk());
    }

    // 6. GUEST cannot access guest-management endpoint.
    @Test
    @WithMockUser(roles = "GUEST")
    void guestShouldReceive403ForGuestEndpoint() throws Exception {

        mockMvc.perform(get("/api/v1/guests/test"))
                .andExpect(status().isForbidden());
    }

    // 7. GUEST can access reservation endpoint.
    @Test
    @WithMockUser(roles = "GUEST")
    void guestShouldAccessReservationEndpoint() throws Exception {

        mockMvc.perform(get("/api/v1/reservations/test"))
                .andExpect(status().isOk());
    }

    // 8. Public authentication endpoint.
    @Test
    void authEndpointShouldBePublic() throws Exception {

        mockMvc.perform(get("/api/v1/auth/test"))
                .andExpect(status().isOk());
    }

    // 9. Public health endpoint.
    @Test
    void healthEndpointShouldBePublic() throws Exception {

        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk());
    }

    // 10. Any other endpoint requires authentication.
    @Test
    @WithMockUser(roles = "GUEST")
    void authenticatedUserShouldAccessOtherAuthenticatedEndpoint()
            throws Exception {

        mockMvc.perform(get("/api/v1/private/test"))
                .andExpect(status().isOk());
    }
}
