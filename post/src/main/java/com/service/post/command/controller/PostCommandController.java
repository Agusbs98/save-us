package com.service.post.command.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.service.post.command.model.post.*;
import com.service.post.command.service.PostCommandService;
import com.service.post.domain.model.Post;

import lombok.RequiredArgsConstructor;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostCommandController {

    private final PostCommandService postCommandService;

    @PostMapping
    public ResponseEntity<Post> createPost(
        @RequestHeader("X-User-Id") String userId,
        @Valid @RequestBody CreatePostCommand newPost) {
        Post createdPost = postCommandService.createPost(userId, newPost);
        return ResponseEntity.ok(createdPost);
    }

    @PostMapping("/{postId}/images")
    public ResponseEntity<Post> addImage(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long postId,
        @Valid @RequestBody AddImageCommand newImage) {
        Post createdPost = postCommandService.addImage(postId,userId, newImage);
        return ResponseEntity.ok(createdPost);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long id,
        @Valid @RequestBody EditPostCommand newPost) {
        Post createdPost = postCommandService.updatePost(id, userId, newPost);
        return ResponseEntity.ok(createdPost);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long id) {
        postCommandService.deletePost(id, userId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{postId}/images/{id}")
    public ResponseEntity<Void> deleteImage(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long postId,
        @PathVariable Long id) {
        postCommandService.deleteImage(postId, id, userId);
        return ResponseEntity.noContent().build();
    }
}
