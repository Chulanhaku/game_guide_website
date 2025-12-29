package com.example.game_guide.controller;

import com.example.game_guide.dto.CreateGuideRequest;
import com.example.game_guide.model.Guide;
import com.example.game_guide.model.User;
import com.example.game_guide.repository.GuideRepository;
import com.example.game_guide.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/guides")
@CrossOrigin(origins = "*")
public class GuideController {

    private final GuideRepository guideRepository;
    private final UserRepository userRepository;

    public GuideController(GuideRepository guideRepository,
                           UserRepository userRepository) {
        this.guideRepository = guideRepository;
        this.userRepository = userRepository;
    }

    @GetMapping
    public List<Guide> listGuides(@RequestParam(required = false) String keyword,
                                  @RequestParam(required = false) String game) {
        if (keyword != null && !keyword.isBlank()) {
            return guideRepository.findByTitleContainingIgnoreCase(keyword);
        }
        if (game != null && !game.isBlank()) {
            return guideRepository.findByGame(game);
        }
        return guideRepository.findAll();
    }

    @GetMapping("/{id}")
    public Guide getGuide(@PathVariable String id) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "攻略不存在"));

        guide.setViewsCount(guide.getViewsCount() + 1);
        guide.setUpdatedAt(Instant.now());
        guideRepository.save(guide);

        return guide;
    }

    @PostMapping
    public Guide createGuide(@RequestBody CreateGuideRequest request) {

        User author = userRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "作者不存在"));

        if (request.getTitle() == null || request.getTitle().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "标题不能为空");
        }

        Guide guide = new Guide();
        guide.setTitle(request.getTitle());
        guide.setGame(request.getGame());
        guide.setTags(request.getTags());
        guide.setContent(request.getContent());
        guide.setAuthorId(author.getId());
        guide.setCreatedAt(Instant.now());
        guide.setUpdatedAt(Instant.now());

        return guideRepository.save(guide);
    }


    @PostMapping("/{id}/like")
    public Guide likeGuide(@PathVariable String id,
                           @RequestParam String userId) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "攻略不存在"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "用户不存在"));


        if (!user.getLikedGuideIds().contains(id)) {
            user.getLikedGuideIds().add(id);
            guide.setLikesCount(guide.getLikesCount() + 1);
            userRepository.save(user);
            guideRepository.save(guide);
        }

        return guide;
    }


    @PostMapping("/{id}/favorite")
    public Guide favoriteGuide(@PathVariable String id,
                               @RequestParam String userId) {
        Guide guide = guideRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "攻略不存在"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "用户不存在"));

        if (!user.getFavoriteGuideIds().contains(id)) {
            user.getFavoriteGuideIds().add(id);
            guide.setFavoritesCount(guide.getFavoritesCount() + 1);
            userRepository.save(user);
            guideRepository.save(guide);
        }

        return guide;
    }
}
