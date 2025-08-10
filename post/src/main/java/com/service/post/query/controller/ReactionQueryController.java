package com.service.post.query.controller;

import com.service.post.query.model.ReactionDTO;
import com.service.post.query.service.ReactionQueryService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts/{postId}/reactions")
@RequiredArgsConstructor
public class ReactionQueryController {

    private final ReactionQueryService reactionQueryService;

    @GetMapping
    public ResponseEntity<List<ReactionDTO>> getAllReactions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @PathVariable Long postId) {
        return ResponseEntity.ok(reactionQueryService.getAllReactions(page, size, postId));
    }
}
