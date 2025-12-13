package com.socialmedia.media.controller;

import com.socialmedia.media.model.MediaFile;
import com.socialmedia.media.service.MediaService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/media")
public class MediaController {

    private MediaService service;

    public MediaController(MediaService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public MediaFile upload(@RequestParam Long userId, @RequestParam MultipartFile file) throws Exception {
        return service.save(userId, file);
    }

    @GetMapping("/user/{userId}")
    public List<MediaFile> getByUser(@PathVariable Long userId) {
        return service.getByUser(userId);
    }
}
