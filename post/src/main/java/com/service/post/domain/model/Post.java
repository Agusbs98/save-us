package com.service.post.domain.model;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "posts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String description;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Image> images;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Comment> comments;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Reaction> reactions;

    @Column(nullable = false)
    private int commentCount;

    @Column(nullable = false)
    private int reactionCount;

    public void incrementComment() {
        commentCount++;
    }

    public void decrementComment() {
        commentCount--;
        if (commentCount < 0)
            commentCount = 0;
    }

    public void incrementReaction() {
        reactionCount++;
    }

    public void decrementReaction() {
        reactionCount--;
        if (reactionCount < 0)
            reactionCount = 0;
    }
}
