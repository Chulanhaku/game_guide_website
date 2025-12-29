package com.example.game_guide.repository;

import com.example.game_guide.model.Guide;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface GuideRepository extends MongoRepository<Guide, String> {


    List<Guide> findByGame(String game);

    List<Guide> findByTitleContainingIgnoreCase(String keyword);

    List<Guide> findByAuthorId(String authorId);
}
