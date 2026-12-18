package com.example.One_to_many.Repo;

import com.example.One_to_many.Entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRep extends JpaRepository<Category ,Long> {

}
