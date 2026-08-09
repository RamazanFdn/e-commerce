package com.ecommerce.service;

import com.ecommerce.dto.RefreshTokenDto;
import com.ecommerce.model.User;

public interface IRefreshTokenService {

    public RefreshTokenDto saveRefreshToken(User user);
}
