package com.example.testingcapstone2.Service;

import com.example.testingcapstone2.ApiResponse.ApiException;
import com.example.testingcapstone2.Model.Review;
import com.example.testingcapstone2.Model.Tester;
import com.example.testingcapstone2.Repository.ReviewRepository;
import com.example.testingcapstone2.Repository.TesterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepository reviewRepository;
    private final AiService aiService;
    private final EmailService emailService;
    private final TesterRepository testerRepository;


    public List<Review> getAll() {
        return reviewRepository.findAll();
    }

    public void addReview(Review review) {

        if (reviewRepository.checkTesterExists(review.getTesterId()) == 0) {
            throw new ApiException("Tester does not exist") ;
        }

        if (reviewRepository.checkProductExists(review.getProductId()) == 0) {
            throw new ApiException("Product does not exist") ;
        }

        review.setReviewDate(LocalDate.now());

        reviewRepository.save(review);

        Tester tester = testerRepository.findTesterByTesterId(review.getTesterId());

        String subject = "Thank You for Submitting Your Review";
        String message = """
            Hi %s,

            Thank you for taking the time to review the product.
            Your feedback has been successfully submitted and recorded.

            We appreciate your effort and value your honest opinion.
            Your insights help us improve and deliver better experiences.

            Thank you again for being part of our testing community!

            Best regards,
            TestBridge Team
            """.formatted(tester.getName());

        emailService.sendEmail(tester.getEmail(), subject, message);

    }

    public void updateReview(Integer id, Review review) {
        Review old = reviewRepository.findReviewByReviewId(id);
        if (old == null){
            throw new ApiException("Review not found");
        }

        if (reviewRepository.checkTesterExists(review.getTesterId()) == 0) {
            throw new ApiException("Tester does not exist") ;
        }

        if (reviewRepository.checkProductExists(review.getProductId()) == 0) {
            throw new ApiException("Product does not exist") ;
        }

        old.setTesterId(review.getTesterId());
        old.setProductId(review.getProductId());
        old.setColorAccuracy(review.getColorAccuracy());
        old.setUsability(review.getUsability());
        old.setQuality(review.getQuality());
        old.setDurability(review.getDurability());
        old.setFullReview(review.getFullReview());
        old.setReviewDate(LocalDate.now());

        reviewRepository.save(old);
    }

    public void deleteReview(Integer id) {
        Review review = reviewRepository.findReviewByReviewId(id);
        if (review == null){
            throw new ApiException("Review not found");
        }

        reviewRepository.delete(review);

    }

    //Ai endpoints
    public String analyzeTesterReview(Integer reviewId) {
        Review review = reviewRepository.findReviewByReviewId(reviewId);

        if (review == null){
            throw new ApiException("Review not found") ;
        }

        return aiService.analyzeReview(review.getFullReview());
    }




}
