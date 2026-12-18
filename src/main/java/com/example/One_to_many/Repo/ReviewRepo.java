package com.example.One_to_many.Repo;

import com.example.One_to_many.Entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepo extends JpaRepository<Review,Long> {

    List<Review> findByproduct_id(Long productid);

}
