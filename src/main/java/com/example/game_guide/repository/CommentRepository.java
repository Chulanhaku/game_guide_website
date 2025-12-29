package com.example.game_guide.repository;

import com.example.game_guide.model.Comment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommentRepository extends MongoRepository<Comment, String> {

    List<Comment> findByGuideIdOrderByCreatedAtAsc(String guideId);
}
