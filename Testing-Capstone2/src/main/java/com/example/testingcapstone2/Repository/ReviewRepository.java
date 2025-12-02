package com.example.testingcapstone2.Repository;

import com.example.testingcapstone2.Model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ReviewRepository extends JpaRepository<Review,Integer> {
    Review findReviewByReviewId(Integer reviewId);

    @Query("select count(t) from Tester t where t.testerId = :testerId")
    Integer checkTesterExists(Integer testerId);

    @Query("select count(p) from Product p where p.productId = :productId")
    Integer checkProductExists(Integer productId);
}
