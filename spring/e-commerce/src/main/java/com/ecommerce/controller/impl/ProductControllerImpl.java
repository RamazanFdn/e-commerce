package com.ecommerce.controller.impl;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.controller.IProductController;
import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;
import com.ecommerce.enums.ProductCategory;
import com.ecommerce.service.impl.ProductServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/rest/api/product")
public class ProductControllerImpl implements IProductController {

    private final ProductServiceImpl productServiceImpl;

    ProductControllerImpl(ProductServiceImpl productServiceImpl) {
        this.productServiceImpl = productServiceImpl;
    }

    @Override
    @PostMapping("/save")
    public ResponseEntity<DtoProduct> createNewProduct(@Valid @RequestBody DtoProductIU dtoProductIU) {
        return ResponseEntity.ok(productServiceImpl.createNewProduct(dtoProductIU));
    }

    @Override
    @GetMapping("/{id}")
    public ResponseEntity<DtoProduct> getProductById(@PathVariable(name = "id") Long id) {
        return ResponseEntity.ok(productServiceImpl.getProductById(id));
    }

    @Override
    @PutMapping("/update/{id}")
    public ResponseEntity<DtoProduct> updateProduct(@PathVariable(name = "id") Long id,
            @Valid @RequestBody DtoProductIU dtoProductIU) {
        return ResponseEntity.ok(productServiceImpl.updateProduct(id, dtoProductIU));
    }

    @Override
    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable(name = "id") Long id) {
        productServiceImpl.deleteProduct(id);
    }

    @Override
    @GetMapping("/list")
    public ResponseEntity<Page<DtoProduct>> getAllProducts(@RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) ProductCategory category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            Pageable pageable) {
        return ResponseEntity
                .ok(productServiceImpl.getAllProducts(name, brand, category, minPrice, maxPrice, pageable));
    }

}
