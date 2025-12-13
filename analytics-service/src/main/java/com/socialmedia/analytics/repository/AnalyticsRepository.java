package com.socialmedia.analytics.repository;

import com.socialmedia.analytics.model.AnalyticsEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalyticsRepository extends JpaRepository<AnalyticsEvent, Long> {

    List<AnalyticsEvent> findByUserId(Long userId);

    List<AnalyticsEvent> findByEventType(String type);
}
