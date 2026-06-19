package com.cts.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PersonRequestDTO(

        @NotBlank(message = "Person name is required")
        String personName,

        @Email(message = "Invalid email")
        String email,

        @NotBlank(message = "Passport number is required")
        String passportNumber,

        @NotBlank(message = "Country is required")
        String country

) {
}
