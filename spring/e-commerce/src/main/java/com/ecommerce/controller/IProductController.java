package com.ecommerce.controller;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;
import com.ecommerce.enums.ProductCategory;

public interface IProductController {
    public ResponseEntity<DtoProduct> createNewProduct(DtoProductIU dtoProductIU);

    public ResponseEntity<DtoProduct> getProductById(Long id);

    public ResponseEntity<DtoProduct> updateProduct(Long id, DtoProductIU dtoProductIU);

    public void deleteProduct(Long id);

    public ResponseEntity<Page<DtoProduct>> getAllProducts(String name, String brand, ProductCategory category,
            BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);
}
