package com.embarkX.firstJobApp.Service;

import com.embarkX.firstJobApp.Entity.Review;

import java.util.List;

public interface ReviewService {

    List<Review> getAllReviews(Long companyId);

    void addReview(Long companyId, Review review);
}
