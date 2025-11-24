package com.example.darshare.DTO;

import java.time.LocalDate;

public record ContractDTO(
        Long contractId,
        Long userId, // User ID instead of UserDTO
        LocalDate startDate,
        LocalDate endDate,
        String terms,
        String paymentMethod // Enum represented as a String
) {}

