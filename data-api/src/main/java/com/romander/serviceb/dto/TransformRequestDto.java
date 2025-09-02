package com.romander.serviceb.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TransformRequestDto {
    @NotBlank
    private String inputText;
}
