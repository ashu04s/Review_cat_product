package com.example.One_to_many.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateReviewdto {
    private Long proudct_id;
    private Integer rating;
    private String commet;

}
