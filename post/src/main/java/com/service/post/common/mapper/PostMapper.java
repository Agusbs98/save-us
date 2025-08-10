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

    @Mapping(target = "images", source = "images")
    PostDTO postToPostDTO(Post post);
}
