package com.example.One_to_many.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetReviewResponsedto {

    private Long id;
    private Long productid;
    private String productTitle;
    private Integer rating;
    private String commet;

}
