package com.service.post.command.model.post;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddImageCommand {
    private String url;
}
