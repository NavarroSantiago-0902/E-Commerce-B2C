package com.commerce.B2C.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.commerce.B2C.Entity.WishlistHistory;

@Repository
public interface WishlistHistoryRepository extends JpaRepository<WishlistHistory, Long> {
    
    List<WishlistHistory> findByUser_IdOrderByActionDateDesc(Long userId);

    List<WishlistHistory> findByUser_IdAndProduct_Id(Long userId, Long productId);
}
