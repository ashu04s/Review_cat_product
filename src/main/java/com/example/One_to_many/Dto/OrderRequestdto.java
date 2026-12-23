package com.example.One_to_many.Dto;

import com.example.One_to_many.Entity.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class OrderRequestdto {
    private OrderStatus orderStatus;
    private List<Long> productid;

}
