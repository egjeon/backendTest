package me.eungwang.backendtest.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class CategoryTreeDto {
    private Integer id;
    private String name;
    private Integer parentId;
    private String parentName;  // Self JOIN
}
