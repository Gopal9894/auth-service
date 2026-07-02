package com.insuretrack.auth_service.controller;

import com.insuretrack.auth_service.dto.ApiResponse;
import com.insuretrack.auth_service.dto.LoginRequestDTO;
import com.insuretrack.auth_service.dto.RegisterRequestDTO;
import com.insuretrack.auth_service.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ApiResponse register(@Valid @RequestBody RegisterRequestDTO request){
        return authService.register(request);
    }

    @PostMapping("login")
    public ApiResponse login(@Valid @RequestBody LoginRequestDTO request){
        return authService.login(request);
    }
}
