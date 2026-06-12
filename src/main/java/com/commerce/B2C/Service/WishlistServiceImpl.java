package com.commerce.B2C.Service;

import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.commerce.B2C.DTO.RequestDTO.WishlistItemRequest;
import com.commerce.B2C.DTO.ResponseDTO.WishlistHistoryResponse;
import com.commerce.B2C.DTO.ResponseDTO.WishlistItemResponse;
import com.commerce.B2C.Entity.Product;
import com.commerce.B2C.Entity.User;
import com.commerce.B2C.Entity.Wishlist;
import com.commerce.B2C.Entity.WishlistHistory;
import com.commerce.B2C.Repository.ProductRepository;
import com.commerce.B2C.Repository.UserRepository;
import com.commerce.B2C.Repository.WishlistHistoryRepository;
import com.commerce.B2C.Repository.WishlistRepository;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final WishlistHistoryRepository wishlistHistoryRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    @Override
    public List<WishlistItemResponse> getWishlist(Long userId) {
        return wishlistRepository.findByUser_Id(userId)
                .stream()
                .map(this::toItemResponse)
                .collect(Collectors.toList());
    }

    @Override
    public WishlistItemResponse addToWishlist(Long userId, WishlistItemRequest request) {
        User user = findUser(userId);
        Product product = findProduct(request.getProductId());

        if (wishlistRepository.existsByUser_IdAndProduct_Id(userId, product.getId())) {
            throw new RuntimeException("El producto ya está en tu lista de deseos");
        }

        Wishlist wishlist = Wishlist.builder()
                .user(user)
                .product(product)
                .desiredQuantity(request.getDesiredQuantity())
                .build();

        wishlistRepository.save(wishlist);
        saveHistory(user, product, "ADDED", request.getDesiredQuantity());

        return toItemResponse(wishlist);
    }

    @Override
    public WishlistItemResponse updateWishlistItem(Long userId, Long productId, WishlistItemRequest request) {
        Wishlist wishlist = wishlistRepository.findByUser_IdAndProduct_Id(userId, productId)
                .orElseThrow(() -> new RuntimeException("Ítem no encontrado en tu lista de deseos"));

        wishlist.setDesiredQuantity(request.getDesiredQuantity());
        wishlistRepository.save(wishlist);

        saveHistory(wishlist.getUser(), wishlist.getProduct(), "UPDATED", request.getDesiredQuantity());

        return toItemResponse(wishlist);
    }

    @Override
    public void removeFromWishlist(Long userId, Long productId) {
        Wishlist wishlist = wishlistRepository.findByUser_IdAndProduct_Id(userId, productId)
                .orElseThrow(() -> new RuntimeException("Ítem no encontrado en tu lista de deseos"));

        saveHistory(wishlist.getUser(), wishlist.getProduct(), "REMOVED", wishlist.getDesiredQuantity());
        wishlistRepository.delete(wishlist);
    }

    @Override
    public List<WishlistHistoryResponse> getHistory(Long userId) {
        return wishlistHistoryRepository.findByUser_IdOrderByActionDateDesc(userId)
                .stream()
                .map(this::toHistoryResponse)
                .collect(Collectors.toList());
    }

    /**
     * Métodos auxiliares para encontrar entidades y mapear DTOs
     * @param userId
     * @return
     */

    private User findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + userId));
    }

    private Product findProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con ID: " + productId));
    }

    private void saveHistory(User user, Product product, String action, Integer quantity) {
        WishlistHistory history = WishlistHistory.builder()
                .user(user)
                .product(product)
                .action(action)
                .quantity(quantity)
                .build();
        wishlistHistoryRepository.save(history);
    }

    private WishlistItemResponse toItemResponse(Wishlist wishlist) {
        Product p = wishlist.getProduct();
        return WishlistItemResponse.builder()
                .id(wishlist.getId())
                .productId(p.getId())
                .productName(p.getName())
                .productPrice(p.getPrice())
                .desiredQuantity(wishlist.getDesiredQuantity())
                .stockQuantity(p.getStockQuantity())
                .outOfStock(p.getStockQuantity() == 0)
                .addedAt(wishlist.getAddedAt())
                .build();
    }

    private WishlistHistoryResponse toHistoryResponse(WishlistHistory h) {
        return WishlistHistoryResponse.builder()
                .id(h.getId())
                .productId(h.getProduct().getId())
                .productName(h.getProduct().getName())
                .action(h.getAction())
                .quantity(h.getQuantity())
                .actionDate(h.getActionDate())
                .build();
    }
    
}
