package edu.icet.ecom.controller;


import edu.icet.ecom.dto.AuthResponse;
import edu.icet.ecom.dto.LoginRequestDto;
import edu.icet.ecom.dto.RegisterRequestDto;
import edu.icet.ecom.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "REST APIs for User Authentication (Register, Login)")
public class AuthController {
    private final AuthService service;

    @PostMapping("/register")
    @Operation(summary = "Register a new user", description = "Creates a new user account with email and password")
    ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequestDto request){
        return ResponseEntity.status(201).body(service.register(request));
    }

    @PostMapping("/login")
    @Operation(summary = "Login user", description = "Authenticates user and returns JWT token")
    ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequestDto request){
        return ResponseEntity.status(200).body(service.login(request));
    }
}
