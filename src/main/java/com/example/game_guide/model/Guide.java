package com.example.game_guide.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "guides")
public class Guide {

    @Id
    private String id;

    private String title;        
    private String game;          

    private List<String> tags = new ArrayList<>(); 

    private String content;      
    private String authorId;     
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();

    private long likesCount = 0;
    private long favoritesCount = 0;
    private long viewsCount = 0;
}
