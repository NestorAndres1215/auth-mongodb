package com.example.spring_mongodb_jwt_api.service;

import com.example.spring_mongodb_jwt_api.dto.request.LoginRequest;
import com.example.spring_mongodb_jwt_api.dto.request.RegisterRequest;
import com.example.spring_mongodb_jwt_api.dto.response.JwtResponse;
import com.example.spring_mongodb_jwt_api.dto.response.MessageResponse;

public interface AuthService {

    MessageResponse register(RegisterRequest request);

    JwtResponse login(LoginRequest request);

}