package com.commerce.B2C.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.commerce.B2C.DTO.RequestDTO.WishlistItemRequest;
import com.commerce.B2C.DTO.ResponseDTO.MessageResponse;
import com.commerce.B2C.DTO.ResponseDTO.WishlistHistoryResponse;
import com.commerce.B2C.DTO.ResponseDTO.WishlistItemResponse;
import com.commerce.B2C.Service.WishlistService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    // Obtener lista de deseos del usuario
    @GetMapping("/{userId}")
    public ResponseEntity<MessageResponse<List<WishlistItemResponse>>> getWishlist(
            @PathVariable Long userId) {
        List<WishlistItemResponse> items = wishlistService.getWishlist(userId);
        return ResponseEntity.ok(MessageResponse.ok("Lista de deseos", items));
    }

    // Agregar producto a la lista
    @PostMapping("/{userId}")
    public ResponseEntity<MessageResponse<WishlistItemResponse>> addToWishlist(
            @PathVariable Long userId,
            @RequestBody @Valid WishlistItemRequest request) {
        WishlistItemResponse item = wishlistService.addToWishlist(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(MessageResponse.ok("Producto agregado a la lista de deseos", item));
    }

    // Actualizar cantidad deseada
    @PutMapping("/{userId}/{productId}")
    public ResponseEntity<MessageResponse<WishlistItemResponse>> updateWishlistItem(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestBody @Valid WishlistItemRequest request) {
        WishlistItemResponse item = wishlistService.updateWishlistItem(userId, productId, request);
        return ResponseEntity.ok(MessageResponse.ok("Lista de deseos actualizada", item));
    }

    // Eliminar producto de la lista
    @DeleteMapping("/{userId}/{productId}")
    public ResponseEntity<MessageResponse<Void>> removeFromWishlist(
            @PathVariable Long userId,
            @PathVariable Long productId) {
        wishlistService.removeFromWishlist(userId, productId);
        return ResponseEntity.ok(MessageResponse.ok("Producto eliminado de la lista de deseos", null));
    }

    // Historial de movimientos
    @GetMapping("/{userId}/history")
    public ResponseEntity<MessageResponse<List<WishlistHistoryResponse>>> getHistory(
            @PathVariable Long userId) {
        List<WishlistHistoryResponse> history = wishlistService.getHistory(userId);
        return ResponseEntity.ok(MessageResponse.ok("Historial de la lista de deseos", history));
    }
}

