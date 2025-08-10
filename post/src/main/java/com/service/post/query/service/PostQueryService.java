package com.service.post.query.service;

import com.service.post.domain.model.Post;
import com.service.post.domain.repository.PostRepository;
import com.service.post.common.mapper.PostMapper;
import com.service.post.query.model.PostDTO;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostQueryService {

    private final PostRepository postRepository;
    private final PostMapper postMapper;

    public List<PostDTO> getAllPosts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Post> postsPage = postRepository.findAll(pageable);
        return postsPage.map(postMapper::postToPostDTO).getContent();
    }

    public PostDTO getPostById(Long id) {
        return postRepository.findById(id)
                .map(postMapper::postToPostDTO)
                .orElse(null);
    }
}
