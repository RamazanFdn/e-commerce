package com.ecommerce.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "RefreshTokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class RefreshToken extends BaseEntity {

    @NotNull(message = "refresh token cannot be null")
    @NotEmpty(message = "refresh token cannot be empty")
    private String refreshToken;

    @NotNull(message = "refresh token expire date cannot be null")
    private Date expireDate;

    @ManyToOne
    @NotNull(message = "refresh token's user cannot be empty")
    private User user;
}
