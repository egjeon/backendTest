package me.eungwang.backendtest.domain.user;

import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.dto.UserOrderSummaryDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper userMapper;

    public List<User> getAll() {
        return userMapper.findAll();
    }

    public User getById(Integer id) {
        return userMapper.findById(id);
    }

    public List<UserOrderSummaryDto> getOrderSummary() {
        return userMapper.findOrderSummary();
    }
}
