package com.example.game_guide.dto;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String userId;
    private String username;
    private String token;  // 先用假 token，后面换成 JWT
}