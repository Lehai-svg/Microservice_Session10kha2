package springbootrestapi.messageservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import springbootrestapi.messageservice.dto.Category;

@Service
@Slf4j
public class ReceiveCategoryEvent {
    //    @KafkaListener(topics = "category-topic", groupId = "category-event-id")
//    public void receiveCategoryEvent(String cateName) {
//        if(cateName != null) {
//            log.info("Received Category Event: Category name: {}", cateName);
//        }
//    }
    @KafkaListener(topics = "category-topic1")
    public void receive(Category category) {

        log.info("Category Id : {}", category.getCateId());
        log.info("Category Name : {}", category.getCateName());

    }
}
