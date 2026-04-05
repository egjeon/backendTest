package me.eungwang.backendtest.domain.review;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewMapper reviewMapper;

    public List<Review> getByProductId(Integer productId) {
        return reviewMapper.findByProductId(productId);
    }

    public List<Review> getByUserEmail(String email) {
        return reviewMapper.findByUserEmail(email);
    }
}
