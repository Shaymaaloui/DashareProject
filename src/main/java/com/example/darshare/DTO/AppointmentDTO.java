package com.example.darshare.DTO;

import java.time.LocalDateTime;

public record AppointmentDTO(
        Long appointmentId,
        Long requesterId, // Requester ID instead of UserDTO
        Long offerId, // Offer ID instead of OfferDTO
        LocalDateTime dateTime,
        String status // E.g., Scheduled, Canceled
) {}

