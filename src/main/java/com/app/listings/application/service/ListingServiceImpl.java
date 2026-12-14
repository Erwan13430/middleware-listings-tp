package com.app.listings.application.service;

import com.app.listings.domain.entity.Listing;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import com.app.listings.domain.repository.ListingRepository;
import com.app.listings.web.dto.ListingRequestDto;
import com.app.listings.domain.exception.ResourceNotFoundException;

/**
 * ListingService implementation.
 * To be completed according to exercise.md (Steps 2-3 - CRUD & security,
 * Step 6 - versioning, Step 7 - geolocation).
 */
@Service
public class ListingServiceImpl implements ListingService {

    private final ListingRepository listingRepository;
    private final UserService userService;

    public ListingServiceImpl(ListingRepository listingRepository, UserService userService) {
        this.listingRepository = listingRepository;
        this.userService = userService;
    }

    @Override
    public Listing create(Long ownerId, ListingRequestDto dto) {
        Listing listing = new Listing()
                .withTitle(dto.getTitle())
                .withDescription(dto.getDescription())
                .withPrice(dto.getPrice())
                .withCategory(dto.getCategory())
                .withOwner(userService.findById(ownerId))
                // Keep the same timestamp precision when creating and reading a listing.
                .withCreationDate(Instant.now().truncatedTo(ChronoUnit.MICROS))
                .withActiveState(true);

        return listingRepository.save(listing);
        //throw new UnsupportedOperationException("Not implemented yet");
    }


    @Override
    public Listing findById(Long id, Long requestingUserId) {
        return listingRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Listing with id " + id + " not found"));
    }

    @Override
    public Listing update(Long id, Long requestingUserId, ListingRequestDto dto) {
        Listing listing = findById(id, requestingUserId).withTitle(dto.getTitle()).withDescription(dto.getDescription()).withPrice(dto.getPrice()).withCategory(dto.getCategory());

        if (dto.getActive() != null) {
            listing.withActiveState(dto.getActive());
        }

        return listingRepository.save(listing);
        //throw new UnsupportedOperationException("Not implemented yet");
    }


    @Override
    public void delete(Long id, Long requestingUserId) {
        Listing listing = findById(id, requestingUserId);
        listingRepository.delete(listing);
    }
}
