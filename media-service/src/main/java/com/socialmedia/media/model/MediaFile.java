package com.socialmedia.media.model;

import javax.persistence.*;

@Entity
@Table(name = "media_files")
public class MediaFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;

    private String filename;

    private String filePath;

    private String fileType;

    public MediaFile() {}

    public MediaFile(Long userId, String filename, String filePath, String fileType) {
        this.userId = userId;
        this.filename = filename;
        this.filePath = filePath;
        this.fileType = fileType;
    }

    // Getters + Setters
    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Long getUserId() { return userId; }

    public void setUserId(Long userId) { this.userId = userId; }

    public String getFilename() { return filename; }

    public void setFilename(String filename) { this.filename = filename; }

    public String getFilePath() { return filePath; }

    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getFileType() { return fileType; }

    public void setFileType(String fileType) { this.fileType = fileType; }
}
