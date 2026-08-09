package com.ecommerce.service;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;

public interface IAuthenticateService {
    public AuthResponse authenticate(AuthRequest request);
}
