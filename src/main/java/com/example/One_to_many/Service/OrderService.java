package com.example.One_to_many.Service;

import com.example.One_to_many.Dto.OrderRequestdto;
import com.example.One_to_many.Dto.OrderResponseDto;
import com.example.One_to_many.Dto.ProductResponseDto;
import com.example.One_to_many.Entity.Order;
import com.example.One_to_many.Entity.Product;
import com.example.One_to_many.Repo.OrderRepo;
import com.example.One_to_many.Repo.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;

    public OrderResponseDto add(OrderRequestdto request) {
        List<Product> products = productRepo.findAllById(request.getProductid());
        Order order = new Order();
        order.setOrderStatus(request.getOrderStatus());
        order.setProducts(products);

     Order savedorder = orderRepo.save(order);
     List<ProductResponseDto> productdto = new ArrayList<>();
     for(Product p : savedorder.getProducts()){
         productdto.add(new ProductResponseDto(p.getId(), p.getName(), p.getPrice()));

     }
     OrderResponseDto dto = new OrderResponseDto();
     dto.setOrderStatus(savedorder.getOrderStatus());
     dto.setProducts(productdto);
     dto.setOrderId(savedorder.getId());

     return dto;




    }

}
