package me.eungwang.backendtest.domain.review;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ReviewMapper {
    List<Review> findByProductId(Integer productId);
    List<Review> findByUserEmail(String email);
}
