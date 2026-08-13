package com.ecommerce.controller.impl;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.controller.IAuthenticationController;
import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.service.impl.AuthenticationServiceImpl;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@RestController
public class AuthenticationControllerImpl implements IAuthenticationController {

    private final AuthenticationServiceImpl authenticationServiceImpl;

    AuthenticationControllerImpl(AuthenticationServiceImpl authenticationServiceImpl) {
        this.authenticationServiceImpl = authenticationServiceImpl;
    }

    @Override
    @PostMapping("/authenticate")
    public ResponseEntity<AuthResponse> authenticate(
            @Valid @RequestBody AuthRequest request,
            HttpServletResponse response) {

        AuthResponse authResponse = authenticationServiceImpl.authenticate(request);

        Cookie accessTokenCookie = new Cookie(
                "accessToken",
                authResponse.getAccessToken());

        accessTokenCookie.setHttpOnly(true);
        accessTokenCookie.setPath("/");
        accessTokenCookie.setMaxAge(60 * 15);

        response.addCookie(accessTokenCookie);

        return ResponseEntity.ok(authResponse);
    }

}
