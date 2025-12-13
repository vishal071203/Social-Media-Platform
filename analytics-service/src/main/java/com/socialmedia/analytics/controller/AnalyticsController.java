package com.socialmedia.analytics.controller;

import com.socialmedia.analytics.model.AnalyticsEvent;
import com.socialmedia.analytics.service.AnalyticsService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private AnalyticsService service;

    public AnalyticsController(AnalyticsService service) {
        this.service = service;
    }

    @PostMapping("/track")
    public AnalyticsEvent track(
            @RequestParam Long userId,
            @RequestParam String eventType,
            @RequestParam(required = false) String metadata) {

        return service.save(userId, eventType, metadata);
    }

    @GetMapping
    public List<AnalyticsEvent> getAll() {
        return service.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<AnalyticsEvent> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }

    @GetMapping("/type/{type}")
    public List<AnalyticsEvent> getByType(@PathVariable String type) {
        return service.getByType(type);
    }
}
