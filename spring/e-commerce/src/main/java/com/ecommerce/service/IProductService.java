package com.ecommerce.service;

import java.util.List;

import com.ecommerce.dto.DtoProduct;
import com.ecommerce.dto.DtoProductIU;

public interface IProductService {

    public DtoProduct createNewProduct(DtoProductIU dtoProductIU);

    public DtoProduct getProductById(Long id);

    public DtoProduct updateProduct(Long id, DtoProductIU dtoProductIU);

    public void deleteProduct(Long id);

    public List<DtoProduct> getAllProducts();
}
