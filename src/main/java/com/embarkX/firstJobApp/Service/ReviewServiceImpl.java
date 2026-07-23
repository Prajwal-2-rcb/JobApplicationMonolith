package com.embarkX.firstJobApp.Service;


import com.embarkX.firstJobApp.Entity.Company;
import com.embarkX.firstJobApp.Entity.Review;
import com.embarkX.firstJobApp.Repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    private final CompanyService companyService;
    private final CompanyServiceImpl companyServiceImpl;

    @Override
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepository.findAllByCompanyId(companyId);
    }

    @Override
    public void addReview(Long companyId, Review review) {

        // Check if the company exists
        Company company=companyService.getCompanyById(companyId);
        log.info("Adding review for companyId: {}, review: {}", companyId, review);

        review.setCompany(company);
        reviewRepository.save(review);


    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        // Check if the company exists
        List<Review> reviews=getAllReviews(companyId);
        return reviews.stream().
                filter(review -> review.getId().equals(reviewId))
                .findFirst().orElse(null);
    }

    @Override
    public boolean deleteReview(Long companyId, Long reviewId) {
        if(companyService.getCompanyById(companyId)!=null
        && reviewRepository.existsById(reviewId)) {
            Review review=reviewRepository.findById(reviewId).orElse(null);
            Company company=review.getCompany();
            company.getReviews().remove(review);
            companyService.updateCompany(company,companyId);
            reviewRepository.deleteById(reviewId);
            return true;

        }
        return false;

    }

    @Override
    public boolean updateReview(Long companyId, Long reviewId, Review updatedReview) {
        if(companyService.getCompanyById(companyId)!=null){
            updatedReview.setCompany(companyService.getCompanyById(companyId));
            updatedReview.setId(reviewId);
            reviewRepository.save(updatedReview);
            return true;
        }
        return false;
    }
}
