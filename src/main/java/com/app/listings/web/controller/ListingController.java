package com.app.listings.web.controller;

import com.app.listings.web.dto.ListingRequestDto;
import com.app.listings.web.dto.ListingResponseDto;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

import com.app.listings.domain.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import java.net.URI;
import java.security.Principal;

import com.app.listings.application.service.ListingService;
import com.app.listings.application.service.UserService;
import com.app.listings.domain.entity.Listing;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.app.listings.web.dto.ListingV2RequestDto;
import com.app.listings.web.dto.ListingV2ResponseDto;

/**
 * LISTINGS controller - base version (before versioning).
 *
 * To do (exercise.md):
 *  - Step 2: wire the five endpoints, pagination (Page) + filters
 *    (category, maxPrice), 201 + Location, 204 on delete
 *  - Step 3: anonymous reads (caller = null); owner-only and hidden-listing
 *    rules are enforced in the service
 *  - Step 6: declare each endpoint for version "1" and "2" (query parameter
 *    ?version=V1|V2, configured in ApiVersioningConfig), V2 visibility
 *  - Step 9 (bonus): distance search on the V2 list
 *
 * The response DTO illustrates the domain/DTO separation.
 */
@RestController
@RequestMapping("/listings")
public class ListingController {

    /* DONE: inject the listing service + the current-user service */
    private final ListingService listingService;
    private final UserService userService;

    public ListingController(ListingService listingService, UserService userService) {
        this.listingService = listingService;
        this.userService = userService;
    }

    @PostMapping(version = "1")
    public ResponseEntity<ListingResponseDto> create(@Valid @RequestBody ListingRequestDto request, Principal principal) {
        // DONE: implement the call to the business service
        Long ownerId = userService.findByEmail(principal.getName()).getId();
        Listing listing = listingService.create(ownerId, request);
        // Build the full URL so the client can follow the Location header to read the new listing.
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(listing.getId()).toUri();

        return ResponseEntity.created(location).body(ListingResponseDto.from(listing));
    }

    @GetMapping(version = "1")
    public Page<ListingResponseDto> list(
            @RequestParam(name = "category", required = false) Category category,
            @RequestParam(name = "maxPrice", required = false) BigDecimal maxPrice,
            @PageableDefault(size = 20) Pageable pageable,
            Principal principal) {
        Long requestingUserId = principal == null ? null : userService.findByEmail(principal.getName()).getId();

        return listingService.list(category, maxPrice, requestingUserId, pageable).map(ListingResponseDto::from);
    }

    @GetMapping(path = "/{id}", version = "1")
    public ListingResponseDto get(@PathVariable Long id, Principal principal) {
        Long requestingUserId = principal == null ? null : userService.findByEmail(principal.getName()).getId();

        Listing listing = listingService.findById(id, requestingUserId);
        return ListingResponseDto.from(listing);
    }
    @PutMapping(path = "/{id}", version = "1")
    public ListingResponseDto update(@PathVariable Long id, @Valid @RequestBody ListingRequestDto request, Principal principal) {
        Long requestingUserId = userService.findByEmail(principal.getName()).getId();
        Listing listing = listingService.update(id, requestingUserId, request);
        return ListingResponseDto.from(listing);
    }

    @DeleteMapping(path = "/{id}", version = "1")
    public ResponseEntity<Void> delete(@PathVariable Long id, Principal principal) {
        Long requestingUserId = userService.findByEmail(principal.getName()).getId();
        listingService.delete(id, requestingUserId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping(version = "2")
    public ResponseEntity<ListingV2ResponseDto> createV2(@Valid @RequestBody ListingV2RequestDto request, Principal principal) {
        Long ownerId = userService.findByEmail(principal.getName()).getId();
        Listing listing = listingService.create(ownerId, request);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(listing.getId()).toUri();

        return ResponseEntity.created(location).body(ListingV2ResponseDto.from(listing, true));
    }

    @GetMapping(version = "2")
    public Page<ListingV2ResponseDto> listV2(
            @RequestParam(name = "category", required = false) Category category,
            @RequestParam(name = "maxPrice", required = false) BigDecimal maxPrice,
            @PageableDefault(size = 20) Pageable pageable,
            Principal principal) {
        Long requestingUserId = principal == null ? null : userService.findByEmail(principal.getName()).getId();

        return listingService.list(category, maxPrice, requestingUserId, pageable)
                .map(listing -> ListingV2ResponseDto.from(
                        listing, listing.getOwner().getId().equals(requestingUserId)));
    }

    @GetMapping(path = "/{id}", version = "2")
    public ListingV2ResponseDto getV2(@PathVariable Long id, Principal principal) {
        Long requestingUserId = principal == null ? null : userService.findByEmail(principal.getName()).getId();

        Listing listing = listingService.findById(id, requestingUserId);
        return ListingV2ResponseDto.from(
                listing, listing.getOwner().getId().equals(requestingUserId));
    }

    @PutMapping(path = "/{id}", version = "2")
    public ListingV2ResponseDto updateV2(@PathVariable Long id, @Valid @RequestBody ListingV2RequestDto request, Principal principal) {
        Long requestingUserId = userService.findByEmail(principal.getName()).getId();
        Listing listing = listingService.update(id, requestingUserId, request);
        return ListingV2ResponseDto.from(listing, true);
    }

    @DeleteMapping(path = "/{id}", version = "2")
    public ResponseEntity<Void> deleteV2(@PathVariable Long id, Principal principal) {
        return delete(id, principal);
    }
}
