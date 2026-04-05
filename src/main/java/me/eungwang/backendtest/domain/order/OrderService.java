package me.eungwang.backendtest.domain.order;

import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.dto.OrderDetailDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderMapper orderMapper;

    public List<Order> getAll() {
        return orderMapper.findAll();
    }

    public List<OrderDetailDto> getAllDetail() {
        return orderMapper.findAllDetail();
    }

    public List<OrderDetailDto> getDetailByUserId(Integer userId) {
        return orderMapper.findDetailByUserId(userId);
    }
}
