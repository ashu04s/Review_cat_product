package com.example.One_to_many.Service;

import com.example.One_to_many.Entity.Category;
import com.example.One_to_many.Entity.Product;
import com.example.One_to_many.Repo.CategoryRep;
import com.example.One_to_many.Repo.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class Productservice {
    private  final ProductRepo productRepo;
    private  final CategoryRep categoryRep;

    public Product add(Product product,Long cat_id){
        Category b = categoryRep.findById(cat_id).orElseThrow(()->new RuntimeException("not found"));

        product.setCategory(b);
        return  productRepo.save(product);

    }
    public List<Product> getbyCat(Long cat_id){
        return productRepo.findByCategoryId(cat_id);
    }

}
