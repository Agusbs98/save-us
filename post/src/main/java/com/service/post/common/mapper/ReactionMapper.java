package com.service.post.common.mapper;

import com.service.post.domain.model.Reaction;
import com.service.post.query.model.ReactionDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReactionMapper {

    ReactionDTO reactionToReactionDTO(Reaction reaction);
}
