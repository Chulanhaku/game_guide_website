package com.example.game_guide.dto;

import lombok.Data;

import java.util.List;

@Data
public class CreateGuideRequest {
    private String title;
    private String game;
    private List<String> tags;
    private String content;

    private String authorId;
}
