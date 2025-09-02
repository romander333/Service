package com.romander.servicea.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SignInRequestDto {
    @Email
    @NotBlank
    private String email;
    @NotBlank
    private String password;
}
