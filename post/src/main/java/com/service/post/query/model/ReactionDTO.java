package com.service.post.query.model;

public class ReactionDTO {
    private Long id;
    private String type;
    private String username;

    public ReactionDTO() {
    }

    public ReactionDTO(Long id, String type, String username) {
        this.id = id;
        this.type = type;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
