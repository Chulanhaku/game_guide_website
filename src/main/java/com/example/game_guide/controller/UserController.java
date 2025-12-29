package com.example.game_guide.controller;

import com.example.game_guide.model.User;
import com.example.game_guide.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*") 
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/test-create")
    public User createTestUser(@RequestParam String username) {
        User user = new User();
        user.setUsername(username);
        user.setPasswordHash("dummy"); 
        return userRepository.save(user);
    }


    @GetMapping
    public List<User> getAll() {
        return userRepository.findAll();
    }
}
