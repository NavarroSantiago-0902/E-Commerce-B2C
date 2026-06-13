package com.commerce.B2C.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.commerce.B2C.DTO.ResponseDTO.MessageResponse;
import com.commerce.B2C.DTO.ResponseDTO.ProductResponse;
import com.commerce.B2C.Service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    
    private final ProductService productService;

        @GetMapping
    public ResponseEntity<MessageResponse<List<ProductResponse>>> getAllProducts() {
        List<ProductResponse> products = productService.getAllProducts();
        return ResponseEntity.ok(MessageResponse.ok("Catálogo de productos", products));
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageResponse<ProductResponse>> getProductById(@PathVariable Long id) {
        ProductResponse product = productService.getProductById(id);
        return ResponseEntity.ok(MessageResponse.ok("Producto encontrado", product));
    }
}
