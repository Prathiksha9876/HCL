
package com.hcl.hotel_booking_system.controller;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import com.hcl.hotel_booking_system.service.RoomTypeService;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.never;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.hcl.hotel_booking_system.dto.response.RoomTypeResponse;
import java.time.LocalDateTime;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import java.util.List;
import com.hcl.hotel_booking_system.security.JwtService;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import com.hcl.hotel_booking_system.repository.AppUserRepository;
import com.hcl.hotel_booking_system.dto.request.RoomTypeRequest;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;


@WebMvcTest(RoomTypeController.class)
@AutoConfigureMockMvc(addFilters = false)
class RoomTypeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RoomTypeService roomTypeService;
    @MockitoBean
    private JwtService jwtService;
    @MockitoBean
    private AppUserRepository appUserRepository;
    @Test
    void getAllRoomTypesShouldReturn200() throws Exception {

        when(roomTypeService.getAllRoomTypes())
                .thenReturn(List.of());

        mockMvc.perform(get("/api/v1/room-types"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray());
    }
    @Test
    void getRoomTypeByIdShouldReturn200() throws Exception {

        LocalDateTime now = LocalDateTime.now();

        RoomTypeResponse response = new RoomTypeResponse(
                1L,
                "Deluxe Premium",
                "Premium deluxe room",
                3,
                "King",
                true,
                now,
                now
        );

        when(roomTypeService.getRoomTypeById(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/v1/room-types/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Deluxe Premium"))
                .andExpect(jsonPath("$.maxOccupancy").value(3))
                .andExpect(jsonPath("$.bedType").value("King"))
                .andExpect(jsonPath("$.active").value(true));

        verify(roomTypeService).getRoomTypeById(1L);
    }
    @Test
    void createRoomTypeShouldReturn201() throws Exception {

        LocalDateTime now = LocalDateTime.now();

        RoomTypeResponse response = new RoomTypeResponse(
                2L,
                "Executive Suite",
                "Spacious executive room",
                4,
                "Queen",
                true,
                now,
                now
        );

        when(roomTypeService.createRoomType(any(RoomTypeRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1/room-types")
                        .contentType(APPLICATION_JSON)
                        .content("""
                            {
                                "name": "Executive Suite",
                                "description": "Spacious executive room",
                                "maxOccupancy": 4,
                                "bedType": "Queen",
                                "active": true
                            }
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.name").value("Executive Suite"))
                .andExpect(jsonPath("$.maxOccupancy").value(4));

        verify(roomTypeService).createRoomType(any(RoomTypeRequest.class));
    }
    @Test
    void createRoomTypeWithInvalidDataShouldReturn400() throws Exception {

        mockMvc.perform(post("/api/v1/room-types")
                        .contentType(APPLICATION_JSON)
                        .content("""
                            {
                                "name": "",
                                "description": "Invalid room",
                                "maxOccupancy": 0,
                                "bedType": "King",
                                "active": true
                            }
                            """))
                .andExpect(status().isBadRequest());

        verify(roomTypeService, never())
                .createRoomType(any(RoomTypeRequest.class));
    }
    @Test
    void updateRoomTypeShouldReturn200() throws Exception {

        LocalDateTime now = LocalDateTime.now();

        RoomTypeResponse response = new RoomTypeResponse(
                1L,
                "Luxury Suite",
                "Updated luxury room",
                5,
                "King",
                true,
                now,
                now
        );

        when(roomTypeService.updateRoomType(
                org.mockito.ArgumentMatchers.eq(1L),
                any(RoomTypeRequest.class)
        )).thenReturn(response);

        mockMvc.perform(put("/api/v1/room-types/1")
                        .contentType(APPLICATION_JSON)
                        .content("""
                            {
                                "name": "Luxury Suite",
                                "description": "Updated luxury room",
                                "maxOccupancy": 5,
                                "bedType": "King",
                                "active": true
                            }
                            """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Luxury Suite"))
                .andExpect(jsonPath("$.maxOccupancy").value(5));

        verify(roomTypeService).updateRoomType(
                org.mockito.ArgumentMatchers.eq(1L),
                any(RoomTypeRequest.class)
        );
    }
    @Test
    void deleteRoomTypeShouldReturn204() throws Exception {

        doNothing().when(roomTypeService).deleteRoomType(1L);

        mockMvc.perform(delete("/api/v1/room-types/1"))
                .andExpect(status().isNoContent());

        verify(roomTypeService).deleteRoomType(1L);
    }
}
