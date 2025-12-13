package com.socialmedia.analytics.service;

import com.socialmedia.analytics.model.AnalyticsEvent;
import com.socialmedia.analytics.repository.AnalyticsRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnalyticsService {

    private AnalyticsRepository repo;

    public AnalyticsService(AnalyticsRepository repo) {
        this.repo = repo;
    }

    public AnalyticsEvent save(Long userId, String eventType, String metadata) {
        AnalyticsEvent event = new AnalyticsEvent(
                userId,
                eventType,
                metadata,
                LocalDateTime.now()
        );

        return repo.save(event);
    }

    public List<AnalyticsEvent> getAll() {
        return repo.findAll();
    }

    public List<AnalyticsEvent> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public List<AnalyticsEvent> getByType(String type) {
        return repo.findByEventType(type);
    }
}
