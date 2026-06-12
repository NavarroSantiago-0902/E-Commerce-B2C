package com.commerce.B2C.Service;

import java.util.List;

import com.commerce.B2C.DTO.RequestDTO.WishlistItemRequest;
import com.commerce.B2C.DTO.ResponseDTO.WishlistHistoryResponse;
import com.commerce.B2C.DTO.ResponseDTO.WishlistItemResponse;

public interface WishlistService {

    List<WishlistItemResponse> getWishlist(Long userId);
    WishlistItemResponse addToWishlist(Long userId, WishlistItemRequest request);
    WishlistItemResponse updateWishlistItem(Long userId, Long productId, WishlistItemRequest request);
    void removeFromWishlist(Long userId, Long productId);
    List<WishlistHistoryResponse> getHistory(Long userId);
    
}
