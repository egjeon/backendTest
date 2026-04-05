package me.eungwang.backendtest.domain.product;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class Product {
    private Integer id;
    private Integer categoryId;
    private String name;
    private Integer price;
    private Integer stock;
    private LocalDateTime createdAt;
}
