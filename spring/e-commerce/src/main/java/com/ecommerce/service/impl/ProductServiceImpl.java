package com.ecommerce.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.IProductService;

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
    public List<DtoProduct> getAllProducts() {

        List<DtoProduct> dtoProducts = new ArrayList<>();

        List<Product> productList = productRepository.findAll();
        for (Product product : productList) {
            DtoProduct dtoProduct = new DtoProduct();
            BeanUtils.copyProperties(product, dtoProduct);
            dtoProducts.add(dtoProduct);
        }

        return dtoProducts;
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
