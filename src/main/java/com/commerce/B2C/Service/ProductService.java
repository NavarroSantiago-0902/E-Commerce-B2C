package com.commerce.B2C.Service;

import java.util.List;

import com.commerce.B2C.DTO.ResponseDTO.ProductResponse;

public interface ProductService {
    
    List<ProductResponse> getAllProducts();
    ProductResponse getProductById(Long id);
}
