package com.service.post.query.controller;

import com.service.post.query.model.CommentDTO;
import com.service.post.query.service.CommentQueryService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts/{postId}/comments")
@RequiredArgsConstructor
public class CommentQueryController {

    private final CommentQueryService commentQueryService;

    @GetMapping
    public ResponseEntity<List<CommentDTO>> getAllComments(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @PathVariable Long postId) {
        return ResponseEntity.ok(commentQueryService.getAllComments(page, size, postId));
    }
}
