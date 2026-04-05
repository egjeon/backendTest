package me.eungwang.backendtest.domain.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.common.response.ApiResponse;
import me.eungwang.backendtest.dto.UserOrderSummaryDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "User", description = "회원 API")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "회원 전체 조회!!!")
    @GetMapping
    public ResponseEntity<ApiResponse<List<User>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(userService.getAll()));
    }

    @Operation(summary = "회원 단건 조회")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<User>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(ApiResponse.ok(userService.getById(id)));
    }

    @Operation(summary = "회원별 주문 요약 (JOIN + SUM)", description = "총 주문수 및 총 구매금액 집계")
    @GetMapping("/order-summary")
    public ResponseEntity<ApiResponse<List<UserOrderSummaryDto>>> getOrderSummary() {
        return ResponseEntity.ok(ApiResponse.ok(userService.getOrderSummary()));
    }
}
