package com.example.One_to_many.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private double price;
    private  String des;

    @ManyToOne
    @JoinColumn(name = "cat_id")
    private  Category category;




    @ManyToMany(mappedBy = "products")
    private List<Order> orders = new ArrayList<>();

}
