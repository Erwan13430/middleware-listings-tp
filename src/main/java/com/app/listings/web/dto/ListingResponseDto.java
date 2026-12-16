package com.app.listings.web.dto;

import java.math.BigDecimal;
import java.time.Instant;

import com.app.listings.domain.Category;
import com.app.listings.domain.entity.Listing;
import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * RESPONSE (output) DTO for a listing.
 * To be completed: fields, getters and fluent setters (returning `this`).
 *
 * Recall:
 *  - a V1 DTO (public fields only, never the private fields)
 *  - a V2 DTO (V1 + negotiable; the private fields - active, address, geo -
 *    included only for the owner)
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ListingResponseDto {
    private final Long id;
    private final String title;
    private final String description;
    private final BigDecimal price;
    private final Category category;
    private final Instant creationDate;

    protected ListingResponseDto(Listing listing) {
        this.id = listing.getId();
        this.title = listing.getTitle();
        this.description = listing.getDescription();
        this.price = listing.getPrice();
        this.category = listing.getCategory();
        this.creationDate = listing.getCreationDate();
    }

    public static ListingResponseDto from(Listing listing) {
        return new ListingResponseDto(listing);
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    public Instant getCreationDate() {
        return creationDate;
    }
}
