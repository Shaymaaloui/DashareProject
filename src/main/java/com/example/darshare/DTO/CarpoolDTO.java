package com.example.darshare.DTO;



public record CarpoolDTO(
        Long carpoolId,
        Long availableSeats,
        String description,
        String destination,
        String departure,
        Long userId) {
}
