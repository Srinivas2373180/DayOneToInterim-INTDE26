package com.cts.dto;

import jakarta.validation.constraints.NotBlank;
import java.util.List;


public record PostRequestDTO(

        @NotBlank(message = "Title is required")
        String title,

        @NotBlank(message = "Content is required")
        String content,

        List<CommentDTO> comments

) {
}
