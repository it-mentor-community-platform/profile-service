package com.itmentorcommunityplatform.profileservice.consumer;

import com.itmentorcommunityplatform.profileservice.dto.event.ReviewCreatedEvent;
import com.itmentorcommunityplatform.profileservice.exception.ValidationException;
import com.itmentorcommunityplatform.profileservice.mapper.ReviewMapper;
import com.itmentorcommunityplatform.profileservice.service.AchievementService;
import com.itmentorcommunityplatform.profileservice.service.ReviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ReviewCreatedConsumer {

    private final ReviewService reviewService;
    private final AchievementService achievementService;
    private final ReviewMapper reviewMapper;

    @KafkaListener(
            topics = "${spring.kafka.topic.reviews-review-created}",
            groupId = "profile-service-cg",
            containerFactory = "multiTypeKafkaListenerContainerFactory"
    )
    public void consumeReviewCreatedEvent(ReviewCreatedEvent event) {
        validateForNull(event);
        log.info("ReviewCreated received: url={}", event.getUrl());

        try {
            reviewService.save(event);
            achievementService.recheckAndAwardAchievements(reviewMapper.achievementData(event));
            log.info("Kafka Consumer: Successfully save review {}", event.getUrl());
        } catch (Exception e) {
            log.error("Kafka Consumer: Error processing event for review: {}",
                    event.getUrl(), e);
        }
    }

    private void validateForNull(ReviewCreatedEvent event) {
        if (event == null) {
            throw new ValidationException("Request is empty!");
        }
    }
}