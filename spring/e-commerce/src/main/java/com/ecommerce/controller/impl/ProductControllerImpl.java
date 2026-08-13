package com.ecommerce.controller.impl;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.controller.IProductController;
import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;
import com.ecommerce.service.impl.ProductServiceImpl;

@RestController
@RequestMapping("/rest/api/product")
public class ProductControllerImpl implements IProductController {

    private final ProductServiceImpl productServiceImpl;

    ProductControllerImpl(ProductServiceImpl productServiceImpl) {
        this.productServiceImpl = productServiceImpl;
    }

    @Override
    @PostMapping("/save")
    public ResponseEntity<DtoProduct> createNewProduct(@RequestBody DtoProductIU dtoProductIU) {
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
            @RequestBody DtoProductIU dtoProductIU) {
        return ResponseEntity.ok(productServiceImpl.updateProduct(id, dtoProductIU));
    }

    @Override
    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable(name = "id") Long id) {
        productServiceImpl.deleteProduct(id);
    }

    @Override
    @GetMapping("/list")
    public ResponseEntity<List<DtoProduct>> getAllProducts() {
        return ResponseEntity.ok(productServiceImpl.getAllProducts());
    }

}
