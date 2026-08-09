package com.ecommerce.controller;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;

public interface IAuthenticationController {
    public AuthResponse authenticate(AuthRequest request);
}
