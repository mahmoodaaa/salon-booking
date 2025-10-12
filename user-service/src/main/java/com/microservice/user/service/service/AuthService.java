package com.microservice.user.service.service;


import com.microservice.user.service.payload.request.SignupDto;
import com.microservice.user.service.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login(String username, String password) throws Exception;
    AuthResponse signup(SignupDto req) throws Exception;
    AuthResponse getAccessTokenFromRefreshToken(String refreshToken) throws Exception;
}
