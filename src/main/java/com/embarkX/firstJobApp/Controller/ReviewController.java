package com.embarkX.firstJobApp.Controller;

import com.embarkX.firstJobApp.Entity.Review;
import com.embarkX.firstJobApp.Service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/companies/{companyId}")
public class ReviewController {

    private final ReviewService reviewService;


    @GetMapping("/reviews")
    public ResponseEntity<List<Review>> getAllReviews(@PathVariable Long companyId) {
        List<Review> reviews = reviewService.getAllReviews(companyId);
        return ResponseEntity.ok(reviews);
    }


    @PostMapping("/reviews")
    public ResponseEntity<String> addReview(@PathVariable Long companyId, @RequestBody Review review) {
        // Here you would typically call a service method to save the review
        reviewService.addReview(companyId, review);
        return ResponseEntity.ok("Review added successfully for company ID: " + companyId);
    }

    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long companyId, @PathVariable Long reviewId) {
        // Here you would typically call a service method to get the review by ID
        // For demonstration, let's assume you have a method in your service to get a review by ID
        Review review = reviewService.getReviewById(companyId, reviewId);
        if (review != null) {
            return ResponseEntity.ok(review);
        } else {
            return ResponseEntity.notFound().build();
        }

    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long companyId, @PathVariable Long reviewId) {
        // Here you would typically call a service method to delete the review by ID
        // For demonstration, let's assume you have a method in your service to delete a review by ID
       boolean value= reviewService.deleteReview(companyId, reviewId);
        if(value){
            return ResponseEntity.ok("Review deleted successfully for company ID: " + companyId + " and review ID: " + reviewId);
        }else{
            return ResponseEntity.notFound().build();
        }
    }


    @PutMapping("/reviews/{reviewId}")
    public ResponseEntity<String> updateReview(@PathVariable Long companyId, @PathVariable Long reviewId, @RequestBody Review updatedReview) {
        // Here you would typically call a service method to update the review by ID
        // For demonstration, let's assume you have a method in your service to update a review by ID
        boolean value=reviewService.updateReview(companyId, reviewId, updatedReview);
        if(value){
            return ResponseEntity.ok("Review updated successfully for company ID: " + companyId + " and review ID: " + reviewId);
        }else{
            return ResponseEntity.notFound().build();
        }

    }

}
