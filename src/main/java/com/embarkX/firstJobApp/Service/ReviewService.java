package com.embarkX.firstJobApp.Service;

import com.embarkX.firstJobApp.Entity.Review;

import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);

    void addReview(Long companyId, Review review);

    Review getReviewById(Long companyId, Long reviewId);

    boolean deleteReview(Long companyId, Long reviewId);

    boolean updateReview(Long companyId, Long reviewId, Review updatedReview);
}
