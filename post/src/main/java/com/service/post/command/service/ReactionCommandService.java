package com.service.post.command.service;

import com.service.post.domain.repository.PostRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.service.post.domain.model.Reaction;
import com.service.post.domain.model.Post;
import com.service.post.domain.repository.ReactionRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReactionCommandService {
    private final ReactionRepository reactionRepository;
    private final PostRepository postRepository;

    @Transactional
    public Reaction addReaction(Long postId, String type, String userId, String username) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new EntityNotFoundException("post not found"));

        Reaction reaction = new Reaction();
        reaction.setType(type);
        reaction.setUserId(userId);
        reaction.setUsername(username);
        reaction.setPost(post);
        post.incrementReaction();
        postRepository.save(post);

        return reactionRepository.save(reaction);
    }

    @Transactional
    public Reaction updateReaction(Long postId, Long reactionId, String userId, String newType) {
        Reaction reaction = reactionRepository.findById(reactionId)
                .orElseThrow(() -> new EntityNotFoundException("reaction not found"));

        if (!reaction.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to update this reaction");
        }

        if (!reaction.getPost().getId().equals(postId)) {
            throw new AccessDeniedException("You are not allowed to update this reaction");
        }

        reaction.setType(newType);
        return reactionRepository.save(reaction);
    }

    @Transactional
    public void deleteReaction(Long postId, Long reactionId, String userId) {
        Reaction reaction = reactionRepository.findById(reactionId)
                .orElseThrow(() -> new EntityNotFoundException("reaction not found"));

        if (!reaction.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to delete this reaction");
        }

        if (!reaction.getPost().getId().equals(postId)) {
            throw new AccessDeniedException("You are not allowed to delete this reaction");
        }

        Post post = reaction.getPost();
        post.decrementReaction();
        postRepository.save(post);
        reactionRepository.deleteById(reactionId);
    }
}
