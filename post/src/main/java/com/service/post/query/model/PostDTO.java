package com.service.post.query.model;

import java.util.List;

public class PostDTO {
    private Long id;
    private String description;
    private List<ImageDTO> images;
    private int commentCount;
    private int reactionCount;

    public PostDTO() {
    }

    public PostDTO(Long id, String description,
            List<ImageDTO> images,
            int commentCount,
            int reactionCount) {
        this.id = id;
        this.description = description;
        this.images = images;
        this.commentCount = commentCount;
        this.reactionCount = reactionCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<ImageDTO> getImages() {
        return images;
    }

    public void setImages(List<ImageDTO> images) {
        this.images = images;
    }

    public int getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(int commentCount) {
        this.commentCount = commentCount;
    }

    public int getReactionCount() {
        return reactionCount;
    }

    public void setReactionCount(int reactionCount) {
        this.reactionCount = reactionCount;
    }
}
