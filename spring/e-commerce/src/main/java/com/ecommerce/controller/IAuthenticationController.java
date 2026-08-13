package com.ecommerce.controller;

import org.springframework.http.ResponseEntity;

import com.ecommerce.dto.AuthRequest;
import com.ecommerce.dto.AuthResponse;

import jakarta.servlet.http.HttpServletResponse;

public interface IAuthenticationController {

    ResponseEntity<AuthResponse> authenticate(AuthRequest request, HttpServletResponse response);
}
