package com.app.listings.ai.tools;

import com.app.listings.domain.exception.ResourceNotFoundException;
import org.springframework.security.access.AccessDeniedException;

final class AiErrorMapper {

    private AiErrorMapper() {

    }

    static RuntimeException toToolError(Exception e) {
        if (e instanceof ResourceNotFoundException) {
            return new IllegalStateException("404 " + e.getMessage());
        }
        if (e instanceof AccessDeniedException) {
            return new IllegalStateException("403 " + e.getMessage());
        }
        return new IllegalStateException("500 " + e.getMessage());
    }

    static RuntimeException invalidArgument(String message) {
        return new IllegalStateException("422 " + message);
    }

}
