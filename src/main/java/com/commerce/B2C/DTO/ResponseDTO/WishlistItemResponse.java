package com.commerce.B2C.DTO.ResponseDTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WishlistItemResponse {
    
    private Long id;
    private Long productId;
    private String productName;
    private BigDecimal productPrice;
    private Integer desiredQuantity;
    private Integer stockQuantity;
    private boolean outOfStock;
    private LocalDateTime addedAt;
}
