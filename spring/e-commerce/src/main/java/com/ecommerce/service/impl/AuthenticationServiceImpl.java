package com.ecommerce.service.impl;

import com.ecommerce.jwt.JwtService;
import com.ecommerce.model.User;
import com.ecommerce.repository.UserRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.RefreshTokenDto;
import com.ecommerce.service.IAuthenticateService;

@Service
public class AuthenticationServiceImpl implements IAuthenticateService {

    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RefreshTokenServiceImpl refreshTokenServiceImpl;

    AuthenticationServiceImpl(AuthenticationManager authenticationManager, JwtService jwtService,
            UserRepository userRepository, RefreshTokenServiceImpl refreshTokenServiceImpl) {
        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.refreshTokenServiceImpl = refreshTokenServiceImpl;
    }

    @Override
    public AuthResponse authenticate(AuthRequest request) {
        UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(request.getUsername(),
                request.getPassword());

        authenticationManager.authenticate(token);
        String accessToken = jwtService.generateToken(request.getUsername());
        User user = userRepository.findByUsername(request.getUsername());
        RefreshTokenDto refreshToken = refreshTokenServiceImpl.saveRefreshToken(user);
        return new AuthResponse(accessToken, refreshToken);
    }

}
