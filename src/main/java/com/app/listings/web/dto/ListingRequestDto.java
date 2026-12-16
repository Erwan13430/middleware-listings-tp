package com.app.listings.web.dto;

import java.math.BigDecimal;

import com.app.listings.domain.Category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
/**
 * REQUEST (input) DTO for creating / updating a listing.
 * To be completed: fields, validation annotations (@Valid, @NotBlank,
 * @Positive, ...) and fluent setters (returning `this`).
 *
 * Recall:
 *  - a V1 DTO (public fields) and a V2 DTO (V1 + negotiable + address/geo)
 *  - request DTO separate from the response DTO
 */
public class ListingRequestDto {
    @NotBlank
    @Size(max = 120)
    private String title;

    @Size(max = 2000)
    private String description;

    @NotNull
    @Positive
    private BigDecimal price;

    @NotNull
    private Category category;

    private Boolean active;

    public String getTitle() {
        return title;
    }

    public ListingRequestDto withTitle(String title) {
        this.title = title;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public ListingRequestDto withDescription(String description) {
        this.description = description;
        return this;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public ListingRequestDto withPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public Category getCategory() {
        return category;
    }

    public ListingRequestDto withCategory(Category category) {
        this.category = category;
        return this;
    }

    public Boolean getActive() {
        return active;
    }

    public ListingRequestDto withActive(Boolean active) {
        this.active = active;
        return this;
    }
}
