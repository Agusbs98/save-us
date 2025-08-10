package com.service.post.query.model;

import java.util.List;

public class PostDTO {
    private Long id;
    private String description;
    private List<ImageDTO> images;
    private int commentCount;
    private int reactionCount;
    /* 
    private List<CommentDTO> comments;
    private List<ReactionDTO> reactions; */

    public PostDTO() {}

    public PostDTO(Long id, String description,
                   List<ImageDTO> images,
                   int commentCount,
                   int reactionCount) {
        this.id = id;
        this.description = description;
        this.images = images;
        this.commentCount = commentCount;
        this.reactionCount = reactionCount;
        /* 
        this.comments = comments;
        this.reactions = reactions; */
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<ImageDTO> getImages() { return images; }
    public void setImages(List<ImageDTO> images) { this.images = images; }

    public int getCommentCount() { return commentCount; }
    public void setCommentCount(int commentCount) { this.commentCount = commentCount; }

    public int getReactionCount() { return reactionCount; }
    public void setReactgetReactionCount(int reactionCount) { this.reactionCount = reactionCount; }
/* 
    public List<CommentDTO> getComments() { return comments; }
    public void setComments(List<CommentDTO> comments) { this.comments = comments; }

    public List<ReactionDTO> getReactions() { return reactions; }
    public void setReactions(List<ReactionDTO> reactions) { this.reactions = reactions; } */
}

