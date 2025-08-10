package com.service.post.query.model;

public class ReactionDTO {
    private Long id;
    private String type;
    private String userName;

    public ReactionDTO() {}

    public ReactionDTO(Long id, String type, String userName) {
        this.id = id;
        this.type = type;
        this.userName = userName;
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

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}

