package me.eungwang.backendtest.domain.order;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class Order {
    private Integer id;
    private Integer userId;
    private String status;
    private Integer totalPrice;
    private LocalDateTime createdAt;
}
