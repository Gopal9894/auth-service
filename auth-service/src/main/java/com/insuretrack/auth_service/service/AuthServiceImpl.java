package com.insuretrack.auth_service.service;

import com.insuretrack.auth_service.dto.ApiResponse;
import com.insuretrack.auth_service.dto.LoginRequestDTO;
import com.insuretrack.auth_service.dto.RegisterRequestDTO;
import com.insuretrack.auth_service.entity.User;
import com.insuretrack.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public ApiResponse register(RegisterRequestDTO request){

        if (userRepository.findByUsername(request.getUsername()).isPresent()){
            return new ApiResponse(false,"Username already exists");
        }
        if (userRepository.findByEmail(request.getEmail()).isPresent()){
            return new ApiResponse(false,"Email already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role("USER")
                .createdAt(LocalDateTime.now())
                .build();
        userRepository.save(user);
        return new ApiResponse(true,"User Register Successfully");
    }
    @Override
    public ApiResponse login(LoginRequestDTO request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElse(null);

        if (user == null){
            return new ApiResponse(false,"Invalid Username");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            return new ApiResponse(false,"Invalid Password");
        }

        return new ApiResponse(true,"User Login Successfully");
    }
}
