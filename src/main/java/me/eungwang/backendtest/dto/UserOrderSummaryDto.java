package me.eungwang.backendtest.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class UserOrderSummaryDto {
    private Integer userId;
    private String userName;
    private String email;
    private Integer orderCount;
    private Integer totalSpent;  // JOIN + SUM
}
