package com.example.review.repository;

import com.example.review.model.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByMenuIdOrderByCreatedAtDesc(Long menuId);
    long countByMenuId(Long menuId);
    List<Review> findByMenuId(Long menuId);

    // 페이징
    Page<Review> findByMenuIdOrderByCreatedAtDesc(Long menuId, Pageable pageable);
}
