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

}
