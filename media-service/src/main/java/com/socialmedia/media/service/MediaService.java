package com.socialmedia.media.service;

import com.socialmedia.media.model.MediaFile;
import com.socialmedia.media.repository.MediaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.List;

@Service
public class MediaService {

    private MediaRepository repo;

    public MediaService(MediaRepository repo) {
        this.repo = repo;
    }

    public MediaFile save(Long userId, MultipartFile file) throws Exception {

        String folder = "uploads/";
        File dir = new File(folder);

        if (!dir.exists()) dir.mkdirs();

        String filePath = folder + file.getOriginalFilename();

        File dest = new File(filePath);
        file.transferTo(dest);

        MediaFile media = new MediaFile(
                userId,
                file.getOriginalFilename(),
                filePath,
                file.getContentType()
        );

        return repo.save(media);
    }

    public List<MediaFile> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }
}
