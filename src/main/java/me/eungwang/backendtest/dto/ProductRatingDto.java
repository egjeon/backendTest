package me.eungwang.backendtest.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class ProductRatingDto {
    private Integer id;
    private String name;
    private Integer price;
    private String categoryName;
    private Double avgRating;    // LEFT JOIN + AVG
    private Integer reviewCount; // LEFT JOIN + COUNT
}
