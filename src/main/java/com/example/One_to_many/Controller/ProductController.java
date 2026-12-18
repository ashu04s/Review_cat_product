package com.example.One_to_many.Controller;

import com.example.One_to_many.Entity.Product;
import com.example.One_to_many.Service.Productservice;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("product")
@RequiredArgsConstructor
public class ProductController {

    private  final Productservice productservice;

    @PostMapping("create/{cat_id}")
    public Product add(@RequestBody Product product, @PathVariable Long cat_id){
        return  productservice.add(product,cat_id);

    }

    @GetMapping("bycat/{cat}")
        public List<Product> getall(@PathVariable Long cat){
            return productservice.getbyCat(cat);

        }
}



