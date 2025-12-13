package com.socialmedia.chat.config;

import com.socialmedia.chat.model.ChatMessage;
import com.socialmedia.chat.repository.ChatMessageRepository;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.time.LocalDateTime;

public class ChatHandler extends TextWebSocketHandler {

    private ChatMessageRepository repo;

    public ChatHandler(ChatMessageRepository repo) {
        this.repo = repo;
    }

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage msg) {
        try {
            String payload = msg.getPayload();

            String[] parts = payload.split(":", 2);
            Long userId = Long.parseLong(parts[0]);
            String text = parts[1];

            ChatMessage message = new ChatMessage(
                    userId,
                    text,
                    LocalDateTime.now()
            );

            repo.save(message);

            session.sendMessage(new TextMessage("Delivered: " + text));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
