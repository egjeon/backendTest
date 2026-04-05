package me.eungwang.backendtest.domain.review;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class Review {
    private Integer id;
    private Integer userId;
    private Integer productId;
    private Short rating;
    private String content;
    private LocalDateTime createdAt;
}
