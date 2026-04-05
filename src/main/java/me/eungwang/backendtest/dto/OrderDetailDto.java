package me.eungwang.backendtest.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class OrderDetailDto {
    private Integer orderId;
    private String userName;
    private String userEmail;
    private String productName;
    private Integer quantity;
    private Integer unitPrice;
    private String orderStatus;
    private LocalDateTime orderedAt;
}
