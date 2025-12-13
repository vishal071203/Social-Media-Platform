package com.socialmedia.post.service;

import com.socialmedia.post.dto.CreatePostRequest;
import com.socialmedia.post.model.Post;
import com.socialmedia.post.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PostService {

    private PostRepository postRepository;

    public PostService(PostRepository repo) {
        this.postRepository = repo;
    }

    public Post create(CreatePostRequest req) {
        Post post = new Post(
                req.getUserId(),
                req.getContent(),
                LocalDateTime.now()
        );
        return postRepository.save(post);
    }

    public List<Post> getAll() {
        return postRepository.findAll();
    }

    public List<Post> getByUser(Long userId) {
        return postRepository.findByUserId(userId);
    }
}
