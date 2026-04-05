package me.eungwang.backendtest.domain.product;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.common.response.ApiResponse;
import me.eungwang.backendtest.dto.ProductRatingDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Product", description = "상품 API")
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @Operation(summary = "상품 전체 조회")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Product>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(productService.getAll()));
    }

    @Operation(summary = "상품 단건 조회")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.ok(productService.getById(id)));
    }

    @Operation(summary = "상품별 평점 조회 (LEFT JOIN + GROUP BY)", description = "카테고리명, 평균 평점, 리뷰 수 포함")
    @GetMapping("/ratings")
    public ResponseEntity<ApiResponse<List<ProductRatingDto>>> getRatings() {
        return ResponseEntity.ok(ApiResponse.ok(productService.getAllWithRating()));
    }

    @Operation(summary = "리뷰 없는 상품 조회 (LEFT JOIN + IS NULL)")
    @GetMapping("/no-review")
    public ResponseEntity<ApiResponse<List<ProductRatingDto>>> getNoReview() {
        return ResponseEntity.ok(ApiResponse.ok(productService.getNoReviewProducts()));
    }

    @Operation(summary = "상품명으로 상품조회")
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Product>> getByName(@RequestParam String name) {
        return ResponseEntity.ok(ApiResponse.ok(productService.getByName(name)));
    }
}
