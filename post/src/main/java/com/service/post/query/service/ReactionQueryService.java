package com.service.post.query.service;

import com.service.post.domain.model.Reaction;
import com.service.post.domain.repository.ReactionRepository;
import com.service.post.common.mapper.ReactionMapper;
import com.service.post.query.model.ReactionDTO;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReactionQueryService {

    private final ReactionRepository reactionRepository;
    private final ReactionMapper ReactionMapper;

    public List<ReactionDTO> getAllReactions(int page, int size, Long postId) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Reaction> postsPage = reactionRepository.findByPostId(postId, pageable);
        return postsPage.map(ReactionMapper::reactionToReactionDTO).getContent();
    }

}
