package com.ecommerce.service;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;
import com.ecommerce.enums.ProductCategory;

public interface IProductService {

    public DtoProduct createNewProduct(DtoProductIU dtoProductIU);

    public DtoProduct getProductById(Long id);

    public DtoProduct updateProduct(Long id, DtoProductIU dtoProductIU);

    public void deleteProduct(Long id);

    public Page<DtoProduct> getAllProducts(String name, String brand, ProductCategory category, BigDecimal minPrice,
            BigDecimal maxPrice,
            Pageable pageable);
}
