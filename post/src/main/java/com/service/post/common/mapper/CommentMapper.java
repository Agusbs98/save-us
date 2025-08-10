package com.service.post.common.mapper;

import com.service.post.domain.model.Comment;
import com.service.post.query.model.CommentDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CommentMapper {

    CommentDTO commentToCommentDTO(Comment comment);
}
