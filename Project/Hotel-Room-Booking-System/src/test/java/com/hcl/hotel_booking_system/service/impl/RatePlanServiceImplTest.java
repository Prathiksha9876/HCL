
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.RatePlanRequest;
import com.hcl.hotel_booking_system.dto.response.RatePlanResponse;
import com.hcl.hotel_booking_system.entity.RatePlan;
import com.hcl.hotel_booking_system.entity.RoomType;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.RatePlanRepository;
import com.hcl.hotel_booking_system.repository.RoomTypeRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RatePlanServiceImplTest {

    @Mock
    private RatePlanRepository ratePlanRepository;

    @Mock
    private RoomTypeRepository roomTypeRepository;

    @InjectMocks
    private RatePlanServiceImpl ratePlanService;

    private RoomType roomType;

    private RatePlanRequest request;

    @BeforeEach
    void setUp() {

        roomType = mock(RoomType.class);

        request = new RatePlanRequest(
                "Standard Rate",
                1L,
                new BigDecimal("4500.00"),
                "INR",
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2027, 12, 31),
                true
        );
    }

    // 1. Create rate plan successfully
    @Test
    void shouldCreateRatePlanSuccessfully() {

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(ratePlanRepository
                .existsByNameIgnoreCaseAndRoomTypeId("Standard Rate", 1L))
                .thenReturn(false);

        when(ratePlanRepository.save(any(RatePlan.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(roomType.getId()).thenReturn(1L);
        when(roomType.getName()).thenReturn("Deluxe Premium");
        when(roomType.getActive()).thenReturn(true);
        RatePlanResponse response =
                ratePlanService.createRatePlan(request);

        assertNotNull(response);
        assertEquals("Standard Rate", response.name());
        assertEquals(1L, response.roomTypeId());
        assertEquals("Deluxe Premium", response.roomTypeName());
        assertEquals(new BigDecimal("4500.00"), response.basePrice());
        assertEquals("INR", response.currency());
        assertTrue(response.active());

        verify(ratePlanRepository).save(any(RatePlan.class));
    }

    // 2. Reject invalid date range
    @Test
    void shouldRejectInvalidDateRange() {

        RatePlanRequest invalidRequest = new RatePlanRequest(
                "Standard Rate",
                1L,
                new BigDecimal("4500.00"),
                "INR",
                LocalDate.of(2027, 12, 31),
                LocalDate.of(2026, 12, 1),
                true
        );

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> ratePlanService.createRatePlan(invalidRequest)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());

        verifyNoInteractions(roomTypeRepository);
        verify(ratePlanRepository, never()).save(any());
    }

    // 3. Reject duplicate rate plan
    @Test
    void shouldRejectDuplicateRatePlan() {

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(ratePlanRepository
                .existsByNameIgnoreCaseAndRoomTypeId("Standard Rate", 1L))
                .thenReturn(true);
        when(roomType.getActive()).thenReturn(true);
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> ratePlanService.createRatePlan(request)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(ratePlanRepository, never()).save(any());
    }

    // 4. Reject nonexistent room type
    @Test
    void shouldRejectWhenRoomTypeDoesNotExist() {

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> ratePlanService.createRatePlan(request)
        );

        verify(ratePlanRepository, never()).save(any());
    }

    // 5. Reject inactive room type
    @Test
    void shouldRejectInactiveRoomType() {

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(roomType.getActive()).thenReturn(false);

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> ratePlanService.createRatePlan(request)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());

        verify(ratePlanRepository, never()).save(any());
    }

    // 6. Get all rate plans
    @Test
    void shouldGetAllRatePlans() {

        RatePlan ratePlan = createRatePlanEntity();

        when(ratePlanRepository.findAll())
                .thenReturn(List.of(ratePlan));
        when(roomType.getId()).thenReturn(1L);
        when(roomType.getName()).thenReturn("Deluxe Premium");
        List<RatePlanResponse> responses =
                ratePlanService.getAllRatePlans();

        assertEquals(1, responses.size());
        assertEquals("Standard Rate", responses.get(0).name());
        assertEquals("Deluxe Premium",
                responses.get(0).roomTypeName());
    }

    // 7. Get rate plans by room type
    @Test
    void shouldGetRatePlansByRoomType() {

        when(roomTypeRepository.existsById(1L))
                .thenReturn(true);

        when(ratePlanRepository.findByRoomTypeId(1L))
                .thenReturn(List.of(createRatePlanEntity()));

        List<RatePlanResponse> responses =
                ratePlanService.getRatePlansByRoomType(1L);

        assertEquals(1, responses.size());
        assertEquals("Standard Rate", responses.get(0).name());

        verify(ratePlanRepository).findByRoomTypeId(1L);
    }

    // 8. Reject missing room type when filtering
    @Test
    void shouldRejectWhenFilteringByMissingRoomType() {

        when(roomTypeRepository.existsById(99L))
                .thenReturn(false);

        assertThrows(
                ResourceNotFoundException.class,
                () -> ratePlanService.getRatePlansByRoomType(99L)
        );

        verify(ratePlanRepository, never()).findByRoomTypeId(any());
    }

    // 9. Get rate plan by ID
    @Test
    void shouldGetRatePlanById() {

        RatePlan ratePlan = createRatePlanEntity();

        when(ratePlanRepository.findById(1L))
                .thenReturn(Optional.of(ratePlan));

        RatePlanResponse response =
                ratePlanService.getRatePlanById(1L);

        assertNotNull(response);
        assertEquals("Standard Rate", response.name());
        assertEquals(new BigDecimal("4500.00"), response.basePrice());
    }

    // 10. Reject missing rate plan
    @Test
    void shouldRejectWhenRatePlanDoesNotExist() {

        when(ratePlanRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> ratePlanService.getRatePlanById(99L)
        );
    }

    // 11. Update rate plan successfully
    @Test
    void shouldUpdateRatePlanSuccessfully() {

        RatePlan existingRatePlan = createRatePlanEntity();

        RatePlanRequest updatedRequest = new RatePlanRequest(
                "Weekend Special",
                1L,
                new BigDecimal("5200.00"),
                "INR",
                LocalDate.of(2026, 12, 1),
                LocalDate.of(2027, 12, 31),
                true
        );

        when(ratePlanRepository.findById(1L))
                .thenReturn(Optional.of(existingRatePlan));

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(ratePlanRepository
                .existsByNameIgnoreCaseAndRoomTypeIdAndIdNot(
                        "Weekend Special", 1L, 1L))
                .thenReturn(false);

        when(ratePlanRepository.save(any(RatePlan.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(roomType.getId()).thenReturn(1L);
        when(roomType.getName()).thenReturn("Deluxe Premium");
        when(roomType.getActive()).thenReturn(true);
        RatePlanResponse response =
                ratePlanService.updateRatePlan(1L, updatedRequest);

        assertEquals("Weekend Special", response.name());
        assertEquals(new BigDecimal("5200.00"), response.basePrice());
        assertEquals("INR", response.currency());

        verify(ratePlanRepository).save(existingRatePlan);
    }

    // 12. Reject duplicate name during update
    @Test
    void shouldRejectDuplicateRatePlanDuringUpdate() {

        RatePlan existingRatePlan = createRatePlanEntity();

        when(ratePlanRepository.findById(1L))
                .thenReturn(Optional.of(existingRatePlan));

        when(roomTypeRepository.findById(1L))
                .thenReturn(Optional.of(roomType));

        when(ratePlanRepository
                .existsByNameIgnoreCaseAndRoomTypeIdAndIdNot(
                        "Standard Rate", 1L, 1L))
                .thenReturn(true);
        when(roomType.getActive()).thenReturn(true);
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> ratePlanService.updateRatePlan(1L, request)
        );

        assertEquals(HttpStatus.CONFLICT, exception.getStatusCode());

        verify(ratePlanRepository, never()).save(any());
    }

    // 13. Reject invalid dates during update
    @Test
    void shouldRejectInvalidDatesDuringUpdate() {

        RatePlanRequest invalidRequest = new RatePlanRequest(
                "Weekend Special",
                1L,
                new BigDecimal("5200.00"),
                "INR",
                LocalDate.of(2027, 12, 31),
                LocalDate.of(2026, 12, 1),
                true
        );

        assertThrows(
                ResponseStatusException.class,
                () -> ratePlanService.updateRatePlan(1L, invalidRequest)
        );

        verify(ratePlanRepository, never()).findById(any());
        verify(ratePlanRepository, never()).save(any());
    }

    // 14. Delete rate plan by deactivating it
    @Test
    void shouldDeactivateRatePlanWhenDeleted() {

        RatePlan existingRatePlan = createRatePlanEntity();

        when(ratePlanRepository.findById(1L))
                .thenReturn(Optional.of(existingRatePlan));

        ratePlanService.deleteRatePlan(1L);

        assertFalse(existingRatePlan.getActive());

        ArgumentCaptor<RatePlan> captor =
                ArgumentCaptor.forClass(RatePlan.class);

        verify(ratePlanRepository).save(captor.capture());

        assertFalse(captor.getValue().getActive());
    }

    // 15. Reject deletion of missing rate plan
    @Test
    void shouldRejectDeletingMissingRatePlan() {

        when(ratePlanRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> ratePlanService.deleteRatePlan(99L)
        );

        verify(ratePlanRepository, never()).save(any());
    }

    // Helper method to create a rate plan entity
    private RatePlan createRatePlanEntity() {

        RatePlan ratePlan = new RatePlan();

        ratePlan.setName("Standard Rate");
        ratePlan.setRoomType(roomType);
        ratePlan.setBasePrice(new BigDecimal("4500.00"));
        ratePlan.setCurrency("INR");
        ratePlan.setStartDate(LocalDate.of(2026, 12, 1));
        ratePlan.setEndDate(LocalDate.of(2027, 12, 31));
        ratePlan.setActive(true);

        return ratePlan;
    }
}
