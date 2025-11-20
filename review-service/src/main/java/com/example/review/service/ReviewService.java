package com.example.review.service;

import com.example.review.model.Review;
import com.example.review.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;

    //페이징
    public Page<Review> getReviews(Long menuId, int page, int size) {
        Pageable pageable = PageRequest.of(page -1, size);
        return reviewRepository.findByMenuIdOrderByCreatedAtDesc(menuId, pageable);
    }

    public Review addReview(Long menuId, String content, int rating, String username) {
        Review review = Review.builder()
                .menuId(menuId)
                .content(content)
                .rating(rating)
                .username(username)
                .build();
        return reviewRepository.save(review);
    }

    public Review updateReview(Long id, String content, int rating) {
        Optional<Review> optionalReview = reviewRepository.findById(id);
        if (optionalReview.isEmpty()) {
            throw new IllegalArgumentException("리뷰를 찾을 수 없습니다.");
        }

        Review review = optionalReview.get();
        review.setContent(content);
        review.setRating(rating);
        return reviewRepository.save(review);
    }

    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    public long getReviewCount(Long menuId) {
        return reviewRepository.countByMenuId(menuId);
    }
}
