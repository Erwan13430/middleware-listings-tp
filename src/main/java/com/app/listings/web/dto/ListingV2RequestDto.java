package com.app.listings.web.dto;

public class ListingV2RequestDto extends ListingRequestDto {

    private Boolean negotiable;
    private String streetAddress;
    private String city;
    private String postalCode;
    private String country;
    private Double latitude;
    private Double longitude;

    public Boolean getNegotiable() {
        return negotiable;
    }

    public ListingV2RequestDto withNegotiable(Boolean negotiable) {
        this.negotiable = negotiable;
        return this;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public ListingV2RequestDto withStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
        return this;
    }

    public String getCity() {
        return city;
    }

    public ListingV2RequestDto withCity(String city) {
        this.city = city;
        return this;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public ListingV2RequestDto withPostalCode(String postalCode) {
        this.postalCode = postalCode;
        return this;
    }

    public String getCountry() {
        return country;
    }

    public ListingV2RequestDto withCountry(String country) {
        this.country = country;
        return this;
    }

    public Double getLatitude() {
        return latitude;
    }

    public ListingV2RequestDto withLatitude(Double latitude) {
        this.latitude = latitude;
        return this;
    }

    public Double getLongitude() {
        return longitude;
    }

    public ListingV2RequestDto withLongitude(Double longitude) {
        this.longitude = longitude;
        return this;
    }
}