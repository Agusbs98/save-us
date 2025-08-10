package com.service.post.command.service;

import com.service.post.domain.repository.PostRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

import com.service.post.domain.model.Comment;
import com.service.post.domain.model.Post;
import com.service.post.domain.repository.CommentRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentCommandService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;

    @Transactional
    public Comment addComment(Long postId, String userId, String userName, String content) {
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new EntityNotFoundException("post not found"));

        Comment comment = new Comment();
        comment.setContent(content);
        comment.setUserId(userId);
        comment.setUsername(userName);
        comment.setPost(post);
        post.incrementComment();
        postRepository.save(post);
        return commentRepository.save(comment);
    }

    @Transactional
    public Comment updateComment(Long commentId, String userId, String newContent) {
        Comment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new EntityNotFoundException("comment not found"));
        
        if (!comment.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to update this comment");
        }
        comment.setContent(newContent);
        return commentRepository.save(comment);
    }

    @Transactional
    public void deleteComment(Long commentId, String userId) {
        Comment comment = commentRepository.findById(commentId)
            .orElseThrow(() -> new EntityNotFoundException("comment not found"));
        
        if (!comment.getUserId().equals(userId)) {
            throw new AccessDeniedException("You are not allowed to delete this comment");
        }
        Post post = comment.getPost();
        post.decrementComment();
        postRepository.save(post);
        commentRepository.deleteById(commentId);
    }
}

