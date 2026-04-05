package me.eungwang.backendtest.domain.category;

import me.eungwang.backendtest.dto.CategoryTreeDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CategoryMapper {
    List<Category> findAll();
    List<CategoryTreeDto> findAllWithParent();  // Self JOIN
}
