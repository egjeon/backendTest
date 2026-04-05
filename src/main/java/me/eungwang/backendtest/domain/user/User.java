package me.eungwang.backendtest.domain.user;

import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
public class User {
    private Integer id;
    private String email;
    private String name;
    private LocalDateTime createdAt;
}
