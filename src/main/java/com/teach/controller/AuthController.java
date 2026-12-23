package com.teach.controller;

import com.teach.dto.req.RegisterReqDTO;
import com.teach.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterReqDTO data) {
        authService.register(data);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User created successfully!");
    }
}