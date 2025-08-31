package com.romander.servicea.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UserResponseDto {
    @NotNull
    private Long id;
    @NotBlank
    private String email;
}
