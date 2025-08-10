package com.service.post.command.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.service.post.command.model.comment.*;
import com.service.post.command.service.CommentCommandService;
import com.service.post.domain.model.Comment;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/posts/{postId}/comments")
@RequiredArgsConstructor
public class CommentCommandController {

    private final CommentCommandService commentCommandService;

    @PostMapping
    public ResponseEntity<Comment> addComment(
        @RequestHeader("X-User-Id") String userId,
        @RequestHeader("X-Username") String username,
        @PathVariable Long postId,
        @Valid @RequestBody CreateCommentCommand newComment) {
        Comment comment = commentCommandService.addComment(postId, userId, username,newComment.getComment());
        return ResponseEntity.ok(comment);
    }

    @PutMapping("/{commentId}")
    public ResponseEntity<Comment> updateComment(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long commentId,
        @Valid @RequestBody CreateCommentCommand newComment) {
        Comment comment =  commentCommandService.updateComment(commentId, userId, newComment.getComment());
        return ResponseEntity.ok(comment);
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long commentId) {
        commentCommandService.deleteComment(commentId, userId);
        return ResponseEntity.noContent().build();
    }
}

