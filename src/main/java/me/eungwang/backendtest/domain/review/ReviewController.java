package me.eungwang.backendtest.domain.review;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.common.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Review", description = "리뷰 API")
@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @Operation(summary = "상품별 리뷰 조회")
    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<List<Review>>> getByProduct(@PathVariable Integer productId) {
        return ResponseEntity.ok(ApiResponse.ok(reviewService.getByProductId(productId)));
    }

    @Operation(summary = "회원별 리뷰 조회", description = "이메일로 회원 식별")
    @Parameter(name = "email", description = "회원 이메일", example = "alice@test.com")
    @GetMapping("/user/{email}")
    public ResponseEntity<ApiResponse<List<Review>>> getByUser(@PathVariable String email) {
        return ResponseEntity.ok(ApiResponse.ok(reviewService.getByUserEmail(email)));
    }
}
