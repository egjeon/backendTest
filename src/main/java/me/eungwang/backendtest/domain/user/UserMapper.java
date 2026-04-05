package me.eungwang.backendtest.domain.user;

import me.eungwang.backendtest.dto.UserOrderSummaryDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    List<User> findAll();
    User findById(Integer id);
    List<UserOrderSummaryDto> findOrderSummary();  // JOIN + SUM
}
