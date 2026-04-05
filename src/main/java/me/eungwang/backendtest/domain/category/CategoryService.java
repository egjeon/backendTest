package me.eungwang.backendtest.domain.category;

import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.dto.CategoryTreeDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryMapper categoryMapper;

    public List<Category> getAll() {
        return categoryMapper.findAll();
    }

    public List<CategoryTreeDto> getAllWithParent() {
        return categoryMapper.findAllWithParent();
    }
}
