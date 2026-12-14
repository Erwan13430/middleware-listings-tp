package com.app.listings.domain.entity;

import com.app.listings.domain.Category;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

/**
 * Listing entity - minimal skeleton.
 *
 * Add your business fields here (title, description, price, category, active,
 * negotiable, streetAddress, city, postalCode, country, latitude, longitude,
 * owner, etc.), plus their getters and setters.
 * Note: setters are FLUENT (each setter returns `this`).
 *
 * Example of a fluent setter:
 *     public Listing withTitle(String title) { this.title = title; return this; }
 */
@Entity
@Table(name = "listing")
public class Listing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(name = "creation_date")
    private Instant creationDate;

    private boolean active;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User owner;

    private Boolean negotiable;

    @Column(name = "street_address", length = 255)
    private String streetAddress;

    @Column(length = 100)
    private String city;

    @Column(name = "postal_code", length = 20)
    private String postalCode;

    @Column(length = 100)
    private String country;

    private Double latitude;
    private Double longitude;

    public Listing withTitle(String title) {
        this.title = title;
        return this;
    }

    public Listing withDescription(String description) {
        this.description = description;
        return this;
    }

    public Listing withPrice(BigDecimal price) {
        this.price = price;
        return this;
    }

    public Listing withCategory(Category category) {
        this.category = category;
        return this;
    }

    public Listing withCreationDate(Instant instant) {
        this.creationDate = instant;
        return this;
    }

    public Listing withActiveState(Boolean state) {
        this.active = state;
        return this;
    }

    public Listing withOwner(User owner) {
        this.owner = owner;
        return this;
    }

    public Listing() {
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

    public boolean isActive() {
        return active;
    }

    public User getOwner() {
        return owner;
    }

    public Boolean getNegotiable() {
        return negotiable;
    }

    public Listing withNegotiable(Boolean negotiable) {
        this.negotiable = negotiable;
        return this;
    }

    public String getStreetAddress() {
        return streetAddress;
    }

    public Listing withStreetAddress(String streetAddress) {
        this.streetAddress = streetAddress;
        return this;
    }

    public String getCity() {
        return city;
    }

    public Listing withCity(String city) {
        this.city = city;
        return this;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public Listing withPostalCode(String postalCode) {
        this.postalCode = postalCode;
        return this;
    }

    public String getCountry() {
        return country;
    }

    public Listing withCountry(String country) {
        this.country = country;
        return this;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Listing withLatitude(Double latitude) {
        this.latitude = latitude;
        return this;
    }

    public Double getLongitude() {
        return longitude;
    }

    public Listing withLongitude(Double longitude) {
        this.longitude = longitude;
        return this;
    }

}
