package com.ecommerce.controller;

import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.RefreshTokenRequest;

public interface IRefreshTokenController {
    public AuthResponse saveRefreshToken(RefreshTokenRequest request);
}
