package com.ecommerce.model;

import java.math.BigDecimal;

import com.ecommerce.enums.ProductCategory;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Products")
@Getter
@Setter
public class Product extends BaseEntity {

    private String name;

    private String description;

    private String brand;

    @Enumerated(EnumType.STRING)
    private ProductCategory category;

    private String sku;

    private String imageUrl;

    private String slug;

    private BigDecimal price;

    private BigDecimal discount;

    private Integer stock;

    private boolean available;

    private boolean active;

    private boolean featured;

}
