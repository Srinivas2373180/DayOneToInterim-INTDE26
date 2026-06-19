package com.cts.dto;

public record PersonResponseDTO(

        Long personId,
        String personName,
        String email,
        String passportNumber,
        String country

) {
}
