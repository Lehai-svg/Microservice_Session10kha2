package ra.demo.service.impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ra.demo.response.Category;
import ra.demo.service.CategoryService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final KafkaTemplate<String, Category> kafkaTemplate;

    @Override
    public Category insertCategory(Category category) {
        kafkaTemplate.send("category-topic1",category);
        return category;
    }

    @Override
    @CircuitBreaker(name = "backendA", fallbackMethod = "fallbackForListCategory")
    public List<Category> getCategories() {
        return List.of(
                new Category("C01","Điện tử",true),
                new Category("C02","Điện thoại",true),
                new Category("C03","Máy tính",true),
                new Category("C04","Laptop",true)
        );
    }

    public List<Category> fallbackForListCategory(Exception ex) {
        return List.of(
                new Category("C01","Điện tử",true),
                new Category("C02","Điện thoại",true),
                new Category("C03","Máy tính",true),
                new Category("C04","Laptop",true)
        );
    }
}
