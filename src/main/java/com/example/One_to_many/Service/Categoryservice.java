package com.example.One_to_many.Service;

import com.example.One_to_many.Dto.ResponseCategorydto;
import com.example.One_to_many.Entity.Category;
import com.example.One_to_many.Repo.CategoryRep;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class Categoryservice {

    private final CategoryRep categoryRep;

    public Category create(Category category){
        Category b = categoryRep.save(category);
        return b ;
    }
    public List<Category> getall(){
        return  categoryRep.findAll();
    }

    public ResponseCategorydto get(Long id){
        Category a = categoryRep.findById(id).orElseThrow(()->new RuntimeException("not found"));
        ResponseCategorydto dto = new ResponseCategorydto();
        dto.setCat_name(a.getName());
        return dto;
    }
}
