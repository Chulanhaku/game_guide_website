package com.example.game_guide.controller;

import com.example.game_guide.dto.CreateCommentRequest;
import com.example.game_guide.model.Comment;
import com.example.game_guide.model.Guide;
import com.example.game_guide.model.User;
import com.example.game_guide.repository.CommentRepository;
import com.example.game_guide.repository.GuideRepository;
import com.example.game_guide.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin(origins = "*")
public class CommentController {

    private final CommentRepository commentRepository;
    private final GuideRepository guideRepository;
    private final UserRepository userRepository;

    public CommentController(CommentRepository commentRepository,
                             GuideRepository guideRepository,
                             UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.guideRepository = guideRepository;
        this.userRepository = userRepository;
    }


    @GetMapping("/by-guide/{guideId}")
    public List<Comment> listByGuide(@PathVariable String guideId) {
        guideRepository.findById(guideId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "攻略不存在"));

        return commentRepository.findByGuideIdOrderByCreatedAtAsc(guideId);
    }

    @PostMapping
    public Comment createComment(@RequestBody CreateCommentRequest request) {
        Guide guide = guideRepository.findById(request.getGuideId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "攻略不存在"));

        User author = userRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "用户不存在"));

        if (request.getContent() == null || request.getContent().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "评论内容不能为空");
        }

        Comment comment = new Comment();
        comment.setGuideId(guide.getId());
        comment.setAuthorId(author.getId());
        comment.setContent(request.getContent());
        comment.setCreatedAt(Instant.now());

        return commentRepository.save(comment);
    }
}
