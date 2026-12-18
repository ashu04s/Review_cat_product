package com.example.One_to_many.Controller;

import com.example.One_to_many.Dto.CreateReviewdto;
import com.example.One_to_many.Dto.GetReviewResponsedto;
import com.example.One_to_many.Service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/review")
public class ReviewController {
    private final ReviewService reviewService;

    @PostMapping("create")
    public ResponseEntity<GetReviewResponsedto> createReview(
            @RequestBody CreateReviewdto request) {
        GetReviewResponsedto response = reviewService.createReview(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("allReview/{product_id}")
    public ResponseEntity<List<GetReviewResponsedto>> getallReview(@PathVariable Long product_id) {
      List<  GetReviewResponsedto > dto = reviewService.getall(product_id);
       return   ResponseEntity.ok(dto);


    }
}

