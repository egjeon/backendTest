package me.eungwang.backendtest.domain.category;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class Category {
    private Integer id;
    private String name;
    private Integer parentId;
}
