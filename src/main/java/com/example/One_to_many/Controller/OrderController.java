package com.example.One_to_many.Controller;

import com.example.One_to_many.Dto.OrderRequestdto;
import com.example.One_to_many.Dto.OrderResponseDto;
import com.example.One_to_many.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponseDto> addorder(@RequestBody OrderRequestdto order){

        OrderResponseDto orde = orderService.add(order);
        return  ResponseEntity.status(HttpStatus.CREATED).body(orde);

    }


}
