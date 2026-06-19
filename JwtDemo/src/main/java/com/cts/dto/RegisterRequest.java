package com.cts.dto;

import com.cts.model.Role;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
public class RegisterRequest {

    @NotBlank
    private String username;

    @Email
    private String email;

    @Size(min=6)
    private String password;

    private Role role;
}

