package com.example.One_to_many.Service;

import com.example.One_to_many.Dto.CreateReviewdto;
import com.example.One_to_many.Dto.GetReviewResponsedto;
import com.example.One_to_many.Entity.Product;
import com.example.One_to_many.Entity.Review;
import com.example.One_to_many.Repo.ProductRepo;
import com.example.One_to_many.Repo.ReviewRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {
    private final ReviewRepo reviewRepo;
    private  final ProductRepo productRepo;

    public GetReviewResponsedto createReview(CreateReviewdto request){
        Product product = productRepo.findById(request.getProudct_id()).orElseThrow(()->new RuntimeException("not foundt"));

        Review review =  new Review();
        review.setCommet(request.getCommet());
        review.setRating(Long.valueOf(request.getRating()));
        review.setProduct(product);

        Review savedReview = reviewRepo.save(review);

        GetReviewResponsedto dto =  new GetReviewResponsedto();
        dto.setCommet(savedReview.getCommet());
        dto.setRating(Math.toIntExact(savedReview.getRating()));
        dto.setProductid(savedReview.getProduct().getId());
        dto.setProductTitle(product.getName());
        dto.setId(savedReview.getId());

        return dto;




    }
    public List<GetReviewResponsedto> getall(long id){
        List<Review> reviews = reviewRepo.findByproduct_id(id);
        List<GetReviewResponsedto> responseList = new ArrayList<>();

        for (Review review : reviews) {
            GetReviewResponsedto dto = new GetReviewResponsedto();
            dto.setId(review.getId());
            dto.setProductid(review.getProduct().getId());
            dto.setProductTitle(review.getProduct().getName());
            dto.setRating(review.getRating() != null ? Math.toIntExact(review.getRating()) : null);
            dto.setCommet(review.getCommet());

            responseList.add(dto);
        }

        return  responseList;
    }

}
