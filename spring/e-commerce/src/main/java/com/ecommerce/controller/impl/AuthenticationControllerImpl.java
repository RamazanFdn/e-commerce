package com.ecommerce.controller.impl;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.controller.IAuthenticationController;
import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;
import com.ecommerce.service.impl.AuthenticationServiceImpl;

import jakarta.validation.Valid;

@RestController
public class AuthenticationControllerImpl implements IAuthenticationController {

    private final AuthenticationServiceImpl authenticationServiceImpl;

    AuthenticationControllerImpl(AuthenticationServiceImpl authenticationServiceImpl) {
        this.authenticationServiceImpl = authenticationServiceImpl;
    }

    @Override
    @PostMapping("/authenticate")
    public AuthResponse authenticate(@Valid @RequestBody AuthRequest request) {
        return authenticationServiceImpl.authenticate(request);
    }

}
