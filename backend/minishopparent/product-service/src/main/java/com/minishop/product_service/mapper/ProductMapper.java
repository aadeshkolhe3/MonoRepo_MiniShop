//package com.minishop.product_service.mapper;
//
//import com.minishop.product_service.dto.ProductRequest;
//import com.minishop.product_service.dto.ProductResponse;
//import com.minishop.product_service.model.Product;
//import org.springframework.stereotype.Component;
//
///** Converts between Product entities and DTOs. */
//@Component
//public class ProductMapper {
//
//    public Product toEntity(ProductRequest request) {
//        return new Product(null, request.name(), request.price());
//    }
//
//    public ProductResponse toResponse(Product product) {
//        return new ProductResponse(product.getId(), product.getName(), product.getPrice());
//    }
//}
