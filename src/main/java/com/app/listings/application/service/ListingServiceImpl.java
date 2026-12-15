package com.app.listings.application.service;

import com.app.listings.domain.entity.Listing;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

import com.app.listings.domain.repository.ListingRepository;
import com.app.listings.web.dto.ListingRequestDto;
import com.app.listings.domain.exception.ResourceNotFoundException;

import java.math.BigDecimal;

import com.app.listings.domain.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.security.access.AccessDeniedException;

import com.app.listings.web.dto.ListingV2RequestDto;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;

/**
 * ListingService implementation.
 * To be completed according to exercise.md (Steps 2-3 - CRUD & security,
 * Step 6 - versioning, Step 7 - geolocation).
 */
@Service
public class ListingServiceImpl implements ListingService {

    private final ListingRepository listingRepository;
    private final UserService userService;
    private final Counter creationsCounter;

    public ListingServiceImpl(ListingRepository listingRepository, UserService userService,MeterRegistry meterRegistry) {
        this.listingRepository = listingRepository;
        this.userService = userService;
        this.creationsCounter = Counter.builder("listings.creations").register(meterRegistry);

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
        if (dto instanceof ListingV2RequestDto v2) {
            applyV2Fields(listing, v2);
        }

        Listing savedListing = listingRepository.save(listing);
        creationsCounter.increment();
        return savedListing;
    }


    @Override
    public Listing findById(Long id, Long requestingUserId) {
        return listingRepository.findById(id).filter(listing -> listing.isActive()
                        || listing.getOwner().getId().equals(requestingUserId))
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Listing with id " + id + " not found"));
    }

    @Override
    public Page<Listing> list(Category category, BigDecimal maxPrice, Long requestingUserId, Pageable pageable) {
        return listingRepository.search(category, maxPrice, requestingUserId, pageable);
    }

    @Override
    public Listing update(Long id, Long requestingUserId, ListingRequestDto dto) {
        Listing listing = findById(id, requestingUserId);
        requireOwner(listing, requestingUserId);

        listing.withTitle(dto.getTitle())
                .withDescription(dto.getDescription())
                .withPrice(dto.getPrice())
                .withCategory(dto.getCategory());

        if (dto.getActive() != null) {
            listing.withActiveState(dto.getActive());
        }

        if (dto instanceof ListingV2RequestDto v2) {
            applyV2Fields(listing, v2);
        }

        return listingRepository.save(listing);
    }


    @Override
    public void delete(Long id, Long requestingUserId) {
        Listing listing = findById(id, requestingUserId);
        requireOwner(listing, requestingUserId);
        listingRepository.delete(listing);
    }

    private void requireOwner(Listing listing, Long requestingUserId) {
        if (!listing.getOwner().getId().equals(requestingUserId)) {
            throw new AccessDeniedException("Only the owner can modify or delete this listing");
        }
    }

    private void applyV2Fields(Listing listing, ListingV2RequestDto dto) {
        if (dto.getNegotiable() != null) {
            listing.withNegotiable(dto.getNegotiable());
        }
        if (dto.getStreetAddress() != null) {
            listing.withStreetAddress(dto.getStreetAddress());
        }
        if (dto.getCity() != null) {
            listing.withCity(dto.getCity());
        }
        if (dto.getPostalCode() != null) {
            listing.withPostalCode(dto.getPostalCode());
        }
        if (dto.getCountry() != null) {
            listing.withCountry(dto.getCountry());
        }
        if (dto.getLatitude() != null) {
            listing.withLatitude(dto.getLatitude());
        }
        if (dto.getLongitude() != null) {
            listing.withLongitude(dto.getLongitude());
        }
    }
}
