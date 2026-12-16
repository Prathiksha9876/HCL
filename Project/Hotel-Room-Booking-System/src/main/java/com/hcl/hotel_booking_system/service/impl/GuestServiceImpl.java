
package com.hcl.hotel_booking_system.service.impl;

import com.hcl.hotel_booking_system.dto.request.GuestRequest;
import com.hcl.hotel_booking_system.dto.response.GuestResponse;
import com.hcl.hotel_booking_system.entity.Guest;
import com.hcl.hotel_booking_system.exception.ResourceNotFoundException;
import com.hcl.hotel_booking_system.repository.GuestRepository;
import com.hcl.hotel_booking_system.service.GuestService;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class GuestServiceImpl implements GuestService {

    private final GuestRepository guestRepository;

    public GuestServiceImpl(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    @Override
    public GuestResponse createGuest(GuestRequest request) {

        if (guestRepository.existsByEmail(request.email())) {
            throw new DataIntegrityViolationException(
                "Email is already registered"
            );
        }

        Guest guest = new Guest();
        copyRequestToGuest(request, guest);

        return convertToResponse(guestRepository.save(guest));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<GuestResponse> getAllGuests(Pageable pageable) {

        return guestRepository.findAll(pageable)
                .map(this::convertToResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public GuestResponse getGuestById(Long id) {

        Guest guest = findGuest(id);

        return convertToResponse(guest);
    }

    @Override
    public GuestResponse updateGuest(Long id, GuestRequest request) {

        Guest guest = findGuest(id);

        if (guestRepository.existsByEmailAndIdNot(
                request.email(), id)) {
            throw new DataIntegrityViolationException(
                "Email is already registered"
            );
        }

        copyRequestToGuest(request, guest);

        return convertToResponse(guestRepository.save(guest));
    }

    @Override
    public void deleteGuest(Long id) {

        Guest guest = findGuest(id);

        guestRepository.delete(guest);
    }

    private Guest findGuest(Long id) {

        return guestRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Guest not found with ID: " + id
                    )
                );
    }

    private void copyRequestToGuest(
            GuestRequest request, Guest guest) {

        guest.setFirstName(request.firstName());
        guest.setLastName(request.lastName());
        guest.setEmail(request.email());
        guest.setPhoneNumber(request.phoneNumber());
        guest.setAddress(request.address());
    }

    private GuestResponse convertToResponse(Guest guest) {

        return new GuestResponse(
            guest.getId(),
            guest.getFirstName(),
            guest.getLastName(),
            guest.getEmail(),
            guest.getPhoneNumber(),
            guest.getAddress(),
            guest.getCreatedAt(),
            guest.getUpdatedAt()
        );
    }
}
