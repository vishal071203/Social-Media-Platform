package com.socialmedia.post.dto;

public class CreatePostRequest {

    private Long userId;
    private String content;

    public CreatePostRequest() {}

    public CreatePostRequest(Long userId, String content) {
        this.userId = userId;
        this.content = content;
    }

    // Getters + Setters
    public Long getUserId() { return userId; }

    public void setUserId(Long userId) { this.userId = userId; }

    public String getContent() { return content; }

    public void setContent(String content) { this.content = content; }
}
