package com.app.listings.web.dto;

import com.app.listings.domain.entity.Listing;

public class ListingV2ResponseDto extends ListingResponseDto {

    private final Boolean negotiable;
    private final Boolean active;
    private final String streetAddress;
    private final String city;
    private final String postalCode;
    private final String country;
    private final Double latitude;
    private final Double longitude;

    private ListingV2ResponseDto(Listing listing, boolean owner) {
        super(listing);
        this.negotiable = listing.getNegotiable();
        this.active = owner ? listing.isActive() : null;
        this.streetAddress = owner ? listing.getStreetAddress() : null;
        this.city = owner ? listing.getCity() : null;
        this.postalCode = owner ? listing.getPostalCode() : null;
        this.country = owner ? listing.getCountry() : null;
        this.latitude = owner ? listing.getLatitude() : null;
        this.longitude = owner ? listing.getLongitude() : null;
    }

    public static ListingV2ResponseDto from(Listing listing, boolean owner) {
        return new ListingV2ResponseDto(listing, owner);
    }

    public Boolean getNegotiable() {
        return negotiable;
    }

    public Boolean getActive() {
        return active;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public String getCity() {
        return city;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getCountry() {
        return country;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }
}