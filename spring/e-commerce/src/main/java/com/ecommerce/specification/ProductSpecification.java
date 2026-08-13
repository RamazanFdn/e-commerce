package com.ecommerce.specification;

import java.math.BigDecimal;

import org.springframework.data.jpa.domain.Specification;

import com.ecommerce.enums.ProductCategory;
import com.ecommerce.model.Product;

public class ProductSpecification {
        public static Specification<Product> filterProducts(String name,
                        String brand,
                        ProductCategory category,
                        BigDecimal minPrice,
                        BigDecimal maxPrice) {

                Specification<Product> specification = null;

                if (name != null && !name.isBlank()) {
                        specification = (root, query, criteriaBuilder) -> criteriaBuilder.like(
                                        criteriaBuilder.lower(root.get("name")),
                                        "%" + name.toLowerCase() + "%");
                }

                if (brand != null && !brand.isBlank()) {
                        Specification<Product> brandSpecification = (root, query, criteriaBuilder) -> criteriaBuilder
                                        .like(
                                                        criteriaBuilder.lower(root.get("brand")),
                                                        "%" + brand.toLowerCase() + "%");

                        specification = specification == null
                                        ? brandSpecification
                                        : specification.and(brandSpecification);
                }
                if (category != null) {
                        Specification<Product> categorySpecification = (root, query, criteriaBuilder) -> criteriaBuilder
                                        .equal(root.get("category"), category);

                        specification = specification == null
                                        ? categorySpecification
                                        : specification.and(categorySpecification);
                }
                if (minPrice != null) {
                        Specification<Product> minPriceSpecification = (root, query, criteriaBuilder) -> criteriaBuilder
                                        .greaterThanOrEqualTo(root.get("price"), minPrice);

                        specification = specification == null
                                        ? minPriceSpecification
                                        : specification.and(minPriceSpecification);
                }
                if (maxPrice != null) {
                        Specification<Product> maxPriceSpecification = (root, query, criteriaBuilder) -> criteriaBuilder
                                        .lessThanOrEqualTo(root.get("price"), maxPrice);

                        specification = specification == null
                                        ? maxPriceSpecification
                                        : specification.and(maxPriceSpecification);
                }

                return specification;
        }
}
