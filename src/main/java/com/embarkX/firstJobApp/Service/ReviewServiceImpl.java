package com.embarkX.firstJobApp.Service;


import com.embarkX.firstJobApp.Entity.Company;
import com.embarkX.firstJobApp.Entity.Review;
import com.embarkX.firstJobApp.Repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    private final CompanyService companyService;

    @Override
    public List<Review> getAllReviews(Long companyId) {
        return reviewRepository.findAllByCompanyId(companyId);
    }

    @Override
    public void addReview(Long companyId, Review review) {

        // Check if the company exists
        Company company=companyService.getCompanyById(companyId);

        review.setCompany(company);
        reviewRepository.save(review);


    }
}
