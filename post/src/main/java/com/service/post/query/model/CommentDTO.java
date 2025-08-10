package com.service.post.query.model;

public class CommentDTO {
    private Long id;
    private String content;
    private String username;

    public CommentDTO() {}

    public CommentDTO(Long id, String content, String username) {
        this.id = id;
        this.content = content;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}


