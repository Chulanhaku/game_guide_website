package com.example.game_guide.dto;

import lombok.Data;

@Data
public class CreateCommentRequest {
    private String guideId;
    private String authorId;
    private String content;
}
