package com.socialmedia.user.service;

import com.socialmedia.user.dto.RegisterRequest;
import com.socialmedia.user.model.User;
import com.socialmedia.user.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private UserRepository userRepository;
    private BCryptPasswordEncoder encoder;

    public UserService(UserRepository repo, BCryptPasswordEncoder encoder) {
        this.userRepository = repo;
        this.encoder = encoder;
    }

    public User register(RegisterRequest request) {

        User user = new User(
                request.getUsername(),
                request.getEmail(),
                encoder.encode(request.getPassword())
        );

        return userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
