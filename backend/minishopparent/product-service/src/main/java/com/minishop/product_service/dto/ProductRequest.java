//package com.minishop.product_service.dto;
//
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Positive;
//
///**
// * Payload accepted when creating a product.
// * Validation lives here so bad data never reaches the service layer.
// */
//public record ProductRequest(
//        @NotBlank(message = "Name is required") String name,
//        @Positive(message = "Price must be greater than 0") double price
//) {}
