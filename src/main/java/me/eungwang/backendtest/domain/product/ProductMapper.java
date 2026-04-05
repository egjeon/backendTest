package me.eungwang.backendtest.domain.product;

import me.eungwang.backendtest.dto.ProductRatingDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ProductMapper {
    List<Product> findAll();
    Product findById(Integer id);
    List<ProductRatingDto> findAllWithRating();   // LEFT JOIN + GROUP BY
    List<ProductRatingDto> findNoReviewProducts(); // LEFT JOIN + IS NULL
    Product findByName(String name);
}
