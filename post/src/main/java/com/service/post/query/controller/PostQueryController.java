package com.service.post.query.controller;

import com.service.post.query.model.PostDTO;
import com.service.post.query.service.PostQueryService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/posts")
public class PostQueryController {

    private final PostQueryService postQueryService;

    public PostQueryController(PostQueryService postQueryService) {
        this.postQueryService = postQueryService;
    }

    @GetMapping
    public ResponseEntity<List<PostDTO>> getAllPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size ) {
        return ResponseEntity.ok(postQueryService.getAllPosts(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDTO> getPostById(@PathVariable Long id) {
        PostDTO postDTO = postQueryService.getPostById(id);
        if (postDTO == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(postDTO);
    }
}
