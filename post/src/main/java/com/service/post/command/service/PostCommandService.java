package com.service.post.command.service;

import com.service.post.command.model.post.*;
import com.service.post.domain.model.Image;
import com.service.post.domain.model.Post;
import com.service.post.domain.repository.PostRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.access.AccessDeniedException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostCommandService {
    private final PostRepository postRepository;

    @Transactional
    public Post createPost(String userId, CreatePostCommand command) {
        Post post = Post.builder()
                .description(command.getDescription())
                .userId(userId)
                .commentCount(0)
                .reactionCount(0)
                .build();

        if (command.getImages() != null && !command.getImages().isEmpty()) {
            post.setImages( command.getImages().stream()
                    .map(url -> Image.builder()
                            .url(url)
                            .post(post)
                            .build())
                    .collect(Collectors.toList()));
        }

        return postRepository.save(post);
    }

    @Transactional
    public Post addImage(Long postId, String userId, AddImageCommand img) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new EntityNotFoundException("Post not found with id " + postId));

        if (!post.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to delete this post");
        }
        
        Image newImage = new Image();
        newImage.setUrl(img.getUrl());
        newImage.setPost(post);

        post.getImages().add(newImage);

        return postRepository.save(post);
    }

    @Transactional
    public Post updatePost(Long postId, String userId, EditPostCommand command) {
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new EntityNotFoundException("post not found"));
        
        if (!post.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to delete this post");
        }

        post.setDescription(command.getDescription());
        return postRepository.save(post);
    }

    @Transactional
    public void deletePost(Long postId, String userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new EntityNotFoundException("Post not found with id " + postId));

        if (!post.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to delete this post");
        }
        postRepository.deleteById(postId);
    }

    @Transactional
    public void deleteImage(Long postId, Long id, String userId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new EntityNotFoundException("Post not found with id " + postId));

        if (!post.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to delete this post");
        }
        
        Boolean isDeleted = post.getImages().removeIf(img -> img.getId().equals(id));
        if(!isDeleted){
            throw new EntityNotFoundException("Image not found with id " + id);
        }

        postRepository.save(post);

    }
}
