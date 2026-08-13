package com.ecommerce.dto;

import java.math.BigDecimal;

import com.ecommerce.enums.ProductCategory;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DtoProduct {

    private String name;

    private String description;

    private String brand;

    private ProductCategory category;

    private String sku;

    private String slug;

    private BigDecimal price;

    private String imageUrl;

    private BigDecimal discount;

    private Integer stock;

    private boolean available;

    private boolean active;

    private boolean featured;

}
