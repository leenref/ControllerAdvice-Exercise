package com.example.testingcapstone2.Controller;


import com.example.testingcapstone2.ApiResponse.ApiResponse;
import com.example.testingcapstone2.Model.Review;
import com.example.testingcapstone2.Service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/review")
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(reviewService.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@Valid @RequestBody Review review) {
         reviewService.addReview(review);

        return ResponseEntity.status(200).body(new ApiResponse("Review submitted"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable Integer id, @Valid @RequestBody Review review) {
        reviewService.updateReview(id, review);

        return ResponseEntity.status(200).body(new ApiResponse("Review updated"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id) {
         reviewService.deleteReview(id);


        return ResponseEntity.status(200).body(new ApiResponse("Review deleted"));
    }

    //Ai Endpoints
    @GetMapping("/analyze/{id}")
    public ResponseEntity<?> analyzeReview(@PathVariable Integer id) {
        String result = reviewService.analyzeTesterReview(id);


        return ResponseEntity.status(200).body(result);
    }
}
