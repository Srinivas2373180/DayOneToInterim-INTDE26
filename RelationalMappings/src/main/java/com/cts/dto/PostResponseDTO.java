package com.cts.dto;

import java.util.List;

public record PostResponseDTO(

        Long postId,
        String title,
        String content,
        List<String> comments

) {
}
