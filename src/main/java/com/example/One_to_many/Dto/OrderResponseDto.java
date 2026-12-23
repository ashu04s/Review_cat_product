package com.example.One_to_many.Dto;

import com.example.One_to_many.Entity.OrderStatus;
import com.example.One_to_many.Entity.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {
    private Long orderId;
    private OrderStatus orderStatus;
   private List<ProductResponseDto> products = new ArrayList<>();
}