package com.app.listings.web.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.app.listings.application.service.UserService;
import com.app.listings.domain.entity.User;
import com.app.listings.web.dto.UserRequestDto;
import com.app.listings.web.dto.UserResponseDto;
import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;

/**
 * AUTH controller - non-versioned endpoints.
 * The two endpoints below are **stubs** the student wires in exercise.md Step 1:
 *  - POST /auth/register : create the account (201, 409, 422)
 *  - GET  /auth/me       : current HTTP-Basic authenticated account (200 / 401)
 *
 * Everything else (UserDetailsService, hashing, uniqueness, 409 / 422 handlers,
 * filter chain) is already provided — see UserService, GlobalExceptionHandler
 * and SecurityConfig. Note: there is NO login endpoint - authentication is
 * HTTP Basic (Step 1).
 */
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto register(@Valid @RequestBody UserRequestDto dto) {
        User user = userService.register(dto);
        return UserResponseDto.from(user);
        // throw new UnsupportedOperationException("Not implemented yet - exercise.md Step 1");
    }

    @GetMapping("/me")
    public UserResponseDto me(Authentication auth) {
        User user = userService.findByEmail(auth.getName());
        return UserResponseDto.from(user);
        //throw new UnsupportedOperationException("Not implemented yet - exercise.md Step 1");
    }
}
