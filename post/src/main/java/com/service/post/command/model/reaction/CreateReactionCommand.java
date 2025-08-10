package com.service.post.command.model.reaction;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateReactionCommand {
    
    @NotBlank(message = "Reaction cannot be empty")
    @Size(max = 500, message = "Reaction cannot exceed 500 characters")
    private String reaction;
}
