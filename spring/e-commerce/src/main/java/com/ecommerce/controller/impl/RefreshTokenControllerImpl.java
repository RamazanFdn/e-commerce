package com.ecommerce.controller.impl;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.controller.IRefreshTokenController;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.RefreshTokenRequest;
import com.ecommerce.service.impl.RefreshTokenServiceImpl;

import jakarta.validation.Valid;

@RestController
public class RefreshTokenControllerImpl implements IRefreshTokenController {

    private final RefreshTokenServiceImpl refreshTokenServiceImpl;

    RefreshTokenControllerImpl(RefreshTokenServiceImpl refreshTokenServiceImpl) {
        this.refreshTokenServiceImpl = refreshTokenServiceImpl;
    }

    @Override
    @PostMapping("/refresh-token")
    public AuthResponse saveRefreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        return refreshTokenServiceImpl.refreshToken(request);
    }

}
