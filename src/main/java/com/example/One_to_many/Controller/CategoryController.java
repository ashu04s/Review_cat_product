package com.example.One_to_many.Controller;

import com.example.One_to_many.Dto.ResponseCategorydto;
import com.example.One_to_many.Entity.Category;
import com.example.One_to_many.Service.Categoryservice;
import com.example.One_to_many.Service.Productservice;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("category")
@RequiredArgsConstructor
public class CategoryController {

    private final Productservice productservice;
    private final Categoryservice categoryservice;

    @PostMapping("create")
    public Category create(@RequestBody Category cat){
        Category a = categoryservice.create(cat);
        return  a;
    }

    @GetMapping("all")
    public List<Category> getall(){
        return categoryservice.getall();
    }

    @GetMapping("find/{id}")
    public ResponseCategorydto find(
            @PathVariable Long id){
      return  categoryservice.get(id);
    }


}
