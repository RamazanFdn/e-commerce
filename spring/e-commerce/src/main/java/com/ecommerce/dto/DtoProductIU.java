package com.ecommerce.dto;

import java.math.BigDecimal;

import com.ecommerce.enums.ProductCategory;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoProductIU {

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @NotBlank
    private String brand;

    @NotNull
    private ProductCategory category;

    @NotBlank
    private String imageUrl;

    @NotBlank
    private String sku;

    @NotBlank
    private String slug;

    @NotNull
    private BigDecimal price;

}
