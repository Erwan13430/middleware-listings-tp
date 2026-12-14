package com.app.listings.domain.exception;

/**
 * Thrown when a listing cannot be found by its ID
 * (exercise.md Step 2b - 404 Not Found). Thrown by
 * {@code ListingServiceImpl.findById} and mapped to 404 by
 * {@link com.app.listings.web.advice.GlobalExceptionHandler}.
 */

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}