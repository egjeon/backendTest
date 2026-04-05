package me.eungwang.backendtest.domain.category;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.common.response.ApiResponse;
import me.eungwang.backendtest.dto.CategoryTreeDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "Category", description = "카테고리 API")
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @Operation(summary = "카테고리 전체 조회")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Category>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(categoryService.getAll()));
    }

    @Operation(summary = "카테고리 트리 조회 (Self JOIN)", description = "소분류에 대분류명 포함")
    @GetMapping("/tree")
    public ResponseEntity<ApiResponse<List<CategoryTreeDto>>> getTree() {
        return ResponseEntity.ok(ApiResponse.ok(categoryService.getAllWithParent()));
    }
}
