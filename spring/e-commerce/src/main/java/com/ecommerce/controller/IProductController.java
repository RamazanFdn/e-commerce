package com.ecommerce.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;

public interface IProductController {
    public ResponseEntity<DtoProduct> createNewProduct(DtoProductIU dtoProductIU);

    public ResponseEntity<DtoProduct> getProductById(Long id);

    public ResponseEntity<DtoProduct> updateProduct(Long id, DtoProductIU dtoProductIU);

    public void deleteProduct(Long id);

    public ResponseEntity<List<DtoProduct>> getAllProducts();
}
