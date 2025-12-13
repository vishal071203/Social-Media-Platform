package com.socialmedia.user.repository;

import com.socialmedia.user.model.Follower;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FollowerRepository extends JpaRepository<Follower, Long> {

    List<Follower> findByUserId(Long userId);

    boolean existsByUserIdAndFollowerId(Long userId, Long followerId);

}
