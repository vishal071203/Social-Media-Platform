package com.socialmedia.user.model;

import javax.persistence.*;

@Entity
@Table(name = "followers")
public class Follower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private Long followerId;

    public Follower() {}

    public Follower(Long userId, Long followerId) {
        this.userId = userId;
        this.followerId = followerId;
    }

    // Getters + Setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }

    public void setUserId(Long userId) { this.userId = userId; }

    public Long getFollowerId() { return followerId; }

    public void setFollowerId(Long followerId) { this.followerId = followerId; }
}
