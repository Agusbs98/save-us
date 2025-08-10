package com.service.post.command.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.service.post.command.model.reaction.*;
import com.service.post.command.service.ReactionCommandService;
import com.service.post.domain.model.Reaction;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/posts/{postId}/reactions")
@RequiredArgsConstructor
public class ReactionCommandController {

    private final ReactionCommandService reactionCommandService;

    @PostMapping
    public ResponseEntity<Reaction> addReaction(
        @RequestHeader("X-User-Id") String userId,
        @RequestHeader("X-Username") String username,
        @PathVariable Long postId,
        @Valid @RequestBody CreateReactionCommand newReaction) {
        Reaction reaction = reactionCommandService.addReaction(postId, newReaction.getReaction(),userId, username);
        return ResponseEntity.ok(reaction);
    }

    @PutMapping("/{reactionId}")
    public ResponseEntity<Reaction> updateReaction(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long postId,
        @PathVariable Long reactionId,
        @Valid @RequestBody CreateReactionCommand newReaction) {
        Reaction reaction =  reactionCommandService.updateReaction(postId, reactionId, userId, newReaction.getReaction());
        return ResponseEntity.ok(reaction);
    }

    @DeleteMapping("/{reactionId}")
    public ResponseEntity<Void> deleteReaction(
        @RequestHeader("X-User-Id") String userId,
        @PathVariable Long postId,
        @PathVariable Long reactionId) {
        reactionCommandService.deleteReaction(postId, reactionId, userId);
        return ResponseEntity.noContent().build();
    }
}

