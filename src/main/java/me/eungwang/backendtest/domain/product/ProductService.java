package me.eungwang.backendtest.domain.product;

import lombok.RequiredArgsConstructor;
import me.eungwang.backendtest.dto.ProductRatingDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductMapper productMapper;

    public List<Product> getAll() {
        return productMapper.findAll();
    }

    public Product getById(Integer id) {
        return productMapper.findById(id);
    }

    public Product getByName(String name) {
        String keyWord = "%" + name + "%";
        return productMapper.findByName(keyWord);
    }

    public List<ProductRatingDto> getAllWithRating() {
        return productMapper.findAllWithRating();
    }

    public List<ProductRatingDto> getNoReviewProducts() {
        return productMapper.findNoReviewProducts();
    }
}
