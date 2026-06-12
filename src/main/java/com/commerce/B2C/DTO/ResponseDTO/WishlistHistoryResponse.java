package com.commerce.B2C.DTO.ResponseDTO;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WishlistHistoryResponse {
    
    private Long id;
    private Long productId;
    private String productName;
    private String action;
    private Integer quantity;
    private LocalDateTime actionDate;
}
