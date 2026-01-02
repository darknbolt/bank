package org.backend.models;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Announcement {
    @Id
    private Long id;

    @NotNull
    private String title;

    @NotNull
    private String description;

    @NotNull
    private Timestamp timestamp;

    private List<String> mediaPath;

    public Announcement() {}
    public Announcement(String title, String description, Timestamp timestamp) {
        this.title = title;
        this.description = description;
        this.timestamp = timestamp;
    }
    public Announcement(String title, String description, Timestamp timestamp, List<String> mediaPath) {
        this.title = title;
        this.description = description;
        this.timestamp = timestamp;
        this.mediaPath = mediaPath;
    }

    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setTimestamp(Timestamp timestamp) { this.timestamp = timestamp; }
    public void setMediaPath(List<String> mediaPath) { this.mediaPath = mediaPath; }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Timestamp getTimestamp() { return timestamp; }
    public List<String> getMediaPath() { if (mediaPath != null) return mediaPath; return new ArrayList<>(); }
}
