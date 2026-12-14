package com.app.listings.domain.repository;

import java.math.BigDecimal;

import com.app.listings.domain.Category;
import com.app.listings.domain.entity.Listing;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
/**
 * Listing repository. Only JpaRepository is exposed by the skeleton.
 * Add your domain-specific queries here (e.g. findByCategory,
 * findByOwner, geo search by lat/lng, pagination, filters,
 * active=false visibility, etc.) as needed by exercise.md Steps 2, 6 and 9.
 */
public interface ListingRepository extends JpaRepository<Listing, Long> {
    // TODO: add your specific queries.
    @Query("""
        SELECT listing FROM Listing listing
        WHERE (listing.active = true OR listing.owner.id = :requestingUserId)
          AND (:category IS NULL OR listing.category = :category)
          AND (:maxPrice IS NULL OR listing.price <= :maxPrice)
        """)
    Page<Listing> search(
            @Param("category") Category category,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("requestingUserId") Long requestingUserId,
            Pageable pageable);
}
