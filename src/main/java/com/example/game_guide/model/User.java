package com.example.game_guide.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Data
@Document(collection = "users")
public class User {

    @Id
    private String id;

    private String username;
    private String email;
    private String passwordHash;

    private Instant createdAt = Instant.now();

    private List<String> favoriteGuideIds = new ArrayList<>();
    private List<String> likedGuideIds = new ArrayList<>();
}
