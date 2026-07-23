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


}
