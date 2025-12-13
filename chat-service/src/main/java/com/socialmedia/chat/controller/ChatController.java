package com.socialmedia.chat.controller;

import com.socialmedia.chat.model.ChatMessage;
import com.socialmedia.chat.repository.ChatMessageRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private ChatMessageRepository repo;

    public ChatController(ChatMessageRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/messages")
    public List<ChatMessage> getMessages() {
        return repo.findAll();
    }
}
