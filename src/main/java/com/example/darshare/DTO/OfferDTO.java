package com.example.darshare.DTO;

import java.util.List;

public record OfferDTO(
        Long offerId,
        String title,
        String description,
        String location,
        Double price,
        boolean availabilityStatus,
        Long propertyOwnerId
) {}

