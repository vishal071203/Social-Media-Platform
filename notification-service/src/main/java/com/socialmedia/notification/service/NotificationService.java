package com.socialmedia.notification.service;

import com.socialmedia.notification.model.Notification;
import com.socialmedia.notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public Notification create(Long userId, String message, String type) {
        Notification n = new Notification(
                userId,
                message,
                type,
                LocalDateTime.now()
        );
        return repo.save(n);
    }

    public List<Notification> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }
}
