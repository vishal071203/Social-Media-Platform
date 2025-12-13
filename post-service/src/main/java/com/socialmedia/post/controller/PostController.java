package com.socialmedia.post.controller;

import com.socialmedia.post.dto.CreatePostRequest;
import com.socialmedia.post.model.Post;
import com.socialmedia.post.service.PostService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {

    private PostService postService;

    public PostController(PostService service) {
        this.postService = service;
    }

    @PostMapping
    public Post create(@RequestBody CreatePostRequest req) {
        return postService.create(req);
    }

    @GetMapping
    public List<Post> getAll() {
        return postService.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<Post> getByUser(@PathVariable Long userId) {
        return postService.getByUser(userId);
    }
}
