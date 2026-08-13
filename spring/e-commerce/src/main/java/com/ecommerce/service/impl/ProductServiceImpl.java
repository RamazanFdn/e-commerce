package com.ecommerce.service.impl;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;
import com.ecommerce.enums.ProductCategory;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.IProductService;
import com.ecommerce.specification.ProductSpecification;

@Service
public class ProductServiceImpl implements IProductService {

    private final ProductRepository productRepository;

    ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public DtoProduct createNewProduct(DtoProductIU dtoProductIU) {
        Product product = new Product();
        DtoProduct dtoProduct = new DtoProduct();

        product.setCreateDate(new Date());
        BeanUtils.copyProperties(dtoProductIU, product);
        Product dbProduct = productRepository.save(product);
        BeanUtils.copyProperties(dbProduct, dtoProduct);

        return dtoProduct;
    }

    @Override
    public DtoProduct getProductById(Long id) {
        DtoProduct dtoProduct = new DtoProduct();
        Product dbProduct = productRepository.findById(id).get();
        BeanUtils.copyProperties(dbProduct, dtoProduct);
        return dtoProduct;
    }

    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public Page<DtoProduct> getAllProducts(String name, String brand, ProductCategory category, BigDecimal minPrice,
            BigDecimal maxPrice,
            Pageable pageable) {

        Specification<Product> specification = ProductSpecification.filterProducts(
                name,
                brand,
                category,
                minPrice,
                maxPrice);
        Page<Product> productPage = productRepository.findAll(specification, pageable);

        Page<DtoProduct> dtoProductPage = productPage.map(product -> {
            DtoProduct dtoProduct = new DtoProduct();
            BeanUtils.copyProperties(product, dtoProduct);
            return dtoProduct;
        });

        return dtoProductPage;
    }

    @Override
    public DtoProduct updateProduct(Long id, DtoProductIU dtoProductIU) {

        Product product = productRepository.findById(id).get();
        DtoProduct dtoProduct = new DtoProduct();
        BeanUtils.copyProperties(dtoProductIU, product);
        Product dbProduct = productRepository.save(product);
        BeanUtils.copyProperties(dbProduct, dtoProduct);

        return dtoProduct;
    }

}
