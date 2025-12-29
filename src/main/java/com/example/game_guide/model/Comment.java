package com.example.game_guide.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Document(collection = "comments")
public class Comment {

    @Id
    private String id;

    private String guideId;   
    private String authorId;   

    private String content;    

    private Instant createdAt = Instant.now();
}
