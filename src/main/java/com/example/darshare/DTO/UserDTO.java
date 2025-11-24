package com.example.darshare.DTO;

public record UserDTO(
        Long userId,
        String name,
        String email,
        String phoneNumber,
        String role // Enum represented as a String
) {}
