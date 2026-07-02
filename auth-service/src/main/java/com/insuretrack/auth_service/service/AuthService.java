package com.insuretrack.auth_service.service;

import com.insuretrack.auth_service.dto.ApiResponse;
import com.insuretrack.auth_service.dto.LoginRequestDTO;
import com.insuretrack.auth_service.dto.RegisterRequestDTO;

public interface AuthService {

    ApiResponse register(RegisterRequestDTO request);
    ApiResponse login(LoginRequestDTO request);
}