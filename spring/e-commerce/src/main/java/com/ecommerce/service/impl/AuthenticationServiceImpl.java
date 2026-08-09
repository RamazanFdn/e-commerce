package com.ecommerce.service.impl;

import com.ecommerce.jwt.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.service.IAuthenticateService;

@Service
public class AuthenticationServiceImpl implements IAuthenticateService {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    AuthenticationServiceImpl(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Override
    public AuthResponse authenticate(AuthRequest request) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(request.getUsername(),
                request.getPassword());

        authenticationManager.authenticate(token);
        String accessToken = jwtService.generateToken(request.getUsername());

        return null;
    }

}
