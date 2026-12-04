//package com.minishop.product_service.exception;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.web.bind.MethodArgumentNotValidException;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//import org.springframework.web.bind.annotation.ResponseStatus;
//import org.springframework.web.bind.annotation.RestControllerAdvice;
//
//import java.util.Map;
//
///** Converts exceptions into clean JSON error responses for every controller. */
//@RestControllerAdvice
//public class GlobalExceptionHandler {
//
//    @ExceptionHandler(ProductNotFoundException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public Map<String, String> handleNotFound(ProductNotFoundException ex) {
//        return Map.of("error", ex.getMessage());
//    }
//
//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    @ResponseStatus(HttpStatus.BAD_REQUEST)
//    public Map<String, String> handleValidation(MethodArgumentNotValidException ex) {
//        return Map.of("error", ex.getBindingResult().getFieldError().getDefaultMessage());
//    }
//}
