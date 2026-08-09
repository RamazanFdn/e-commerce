package com.ecommerce.service.impl;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.AuthResponse;
import com.ecommerce.dto.RefreshTokenDto;
import com.ecommerce.dto.RefreshTokenRequest;
import com.ecommerce.jwt.JwtService;
import com.ecommerce.model.RefreshToken;
import com.ecommerce.model.User;
import com.ecommerce.repository.RefreshTokenRepository;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.service.IRefreshTokenService;

@Service
public class RefreshTokenServiceImpl implements IRefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;
    private final UserRepository userRepository;

    RefreshTokenServiceImpl(RefreshTokenRepository refreshTokenRepository, JwtService jwtService,
            UserRepository userRepository) {
        this.refreshTokenRepository = refreshTokenRepository;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    @Override
    public RefreshTokenDto saveRefreshToken(User user) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setCreateDate(new Date());
        refreshToken.setExpireDate(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 48));
        refreshToken.setUser(user);
        refreshToken.setRefreshToken(UUID.randomUUID().toString());
        RefreshToken dbRefreshToken = refreshTokenRepository.save(refreshToken);
        RefreshTokenDto refreshTokenDto = new RefreshTokenDto();
        BeanUtils.copyProperties(dbRefreshToken, refreshTokenDto);

        return refreshTokenDto;
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {

        String refreshToken = request.getRefreshToken();
        Optional<RefreshToken> refOptional = refreshTokenRepository.findByRefreshToken(refreshToken);
        if (refOptional.isEmpty()) {
            return null;
        }
        if (refOptional.get().getExpireDate().before(new Date())) {
            return null;
        }
        User user = userRepository.findByUsername(refOptional.get().getUser().getUsername());
        String newAccessToken = jwtService.generateToken(user.getUsername());
        RefreshTokenDto newRefreshTokenDto = saveRefreshToken(user);

        return new AuthResponse(newAccessToken, newRefreshTokenDto);
    }

}
