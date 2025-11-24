package com.example.darshare.DTO;

public record ReviewDTO(
        Long reviewId,
        Long reviewerId, // Reviewer ID instead of UserDTO
        Long offerId, // Offer ID instead of OfferDTO
        String content,
        int rating
) {}
