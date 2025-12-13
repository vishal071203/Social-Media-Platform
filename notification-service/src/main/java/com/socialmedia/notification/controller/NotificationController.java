package com.socialmedia.notification.controller;

import com.socialmedia.notification.model.Notification;
import com.socialmedia.notification.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public Notification create(@RequestParam Long userId,
                               @RequestParam String message,
                               @RequestParam String type) {
        return service.create(userId, message, type);
    }

    @GetMapping("/{userId}")
    public List<Notification> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }
}
