package me.eungwang.backendtest.domain.order;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.common.response.ApiResponse;
import me.eungwang.backendtest.dto.OrderDetailDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Order", description = "주문 API")
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @Operation(summary = "주문 전체 조회")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Order>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok(orderService.getAll()));
    }

    @Operation(summary = "주문 상세 전체 조회 (3중 INNER JOIN)", description = "주문 + 회원 + 상품명 포함")
    @GetMapping("/detail")
    public ResponseEntity<ApiResponse<List<OrderDetailDto>>> getAllDetail() {
        return ResponseEntity.ok(ApiResponse.ok(orderService.getAllDetail()));
    }

    @Operation(summary = "회원별 주문 상세 조회")
    @GetMapping("/detail/user/{userId}")
    public ResponseEntity<ApiResponse<List<OrderDetailDto>>> getDetailByUser(@PathVariable Integer userId) {
        return ResponseEntity.ok(ApiResponse.ok(orderService.getDetailByUserId(userId)));
    }
}
