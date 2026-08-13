package com.ecommerce.dto;

import java.math.BigDecimal;

import org.hibernate.validator.constraints.Length;

import com.ecommerce.enums.ProductCategory;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DtoProductIU {

    @NotBlank(message = "product name cannot be blank")
    @Length(min = 3, max = 30, message = "product name length must be between 3-30 characters")
    private String name;

    @NotBlank(message = "product description cannot be blank")
    @Length(max = 100, message = "too many characters for product description. 100 characters max")
    private String description;

    @NotBlank(message = "product brand cannot be blank")
    private String brand;

    @NotNull(message = "category must be choosen")
    private ProductCategory category;

    @NotBlank(message = "please upload an image of the product")
    private String imageUrl;

    @NotBlank(message = "product stock keeping unit cannot be blank")
    private String sku;

    @NotBlank(message = "product slug cannot be blank")
    private String slug;

    @NotNull(message = "product price cannot be blank")
    @DecimalMin(value = "1.0")
    private BigDecimal price;

    @NotNull(message = "provide a stock number for the product")
    @Min(0)
    private Integer stock;

}
