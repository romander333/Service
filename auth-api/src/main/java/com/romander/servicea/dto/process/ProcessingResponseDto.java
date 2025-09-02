package com.romander.servicea.dto.process;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class ProcessingResponseDto {
    @NotNull
    private Long id;
    @NotNull
    private Long userId;
    @NotBlank
    private String inputText;
    @NotBlank
    private String outputText;
    @NotNull
    private LocalDateTime createdAt;
}
