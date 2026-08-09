package com.ecommerce.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RefreshTokenRequest {

    @NotEmpty(message = "refresh token cannot be empty")
    @NotNull(message = "refresh token cannot be null")
    private String refreshToken;

}
