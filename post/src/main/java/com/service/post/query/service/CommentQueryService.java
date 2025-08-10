package com.service.post.query.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.service.post.common.mapper.CommentMapper;
import com.service.post.domain.model.Comment;
import com.service.post.domain.repository.CommentRepository;
import com.service.post.query.model.CommentDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentQueryService {

    private final CommentRepository commentRepository;
    private final CommentMapper commentMapper;

    public List<CommentDTO> getAllComments(int page, int size, Long postId) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Comment> commentPage = commentRepository.findByPostId(postId, pageable);
        return commentPage.map(commentMapper::commentToCommentDTO).getContent();
    }
}
