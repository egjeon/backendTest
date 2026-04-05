package me.eungwang.backendtest.domain.order;

import me.eungwang.backendtest.dto.OrderDetailDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface OrderMapper {
    List<Order> findAll();
    List<OrderDetailDto> findAllDetail();           // 3중 INNER JOIN
    List<OrderDetailDto> findDetailByUserId(Integer userId);
}
