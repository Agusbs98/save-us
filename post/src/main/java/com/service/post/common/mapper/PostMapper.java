package com.service.post.common.mapper;

import com.service.post.domain.model.*;
import com.service.post.query.model.*;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PostMapper {

    ImageDTO imageToImageDTO(Image image);
    List<ImageDTO> imagesToImageDTOs(List<Image> images);
/* 
    CommentDTO commentToCommentDTO(Comment comment);
    List<CommentDTO> commentsToCommentDTOs(List<Comment> comments);

    ReactionDTO reactionToReactionDTO(Reaction reaction);
    List<ReactionDTO> reactionsToReactionDTOs(List<Reaction> reactions);
 */
    @Mapping(target = "images", source = "images")
    /* 
    @Mapping(target = "comments", source = "comments")
    @Mapping(target = "reactions", source = "reactions") 
    */
    PostDTO postToPostDTO(Post post);
}
