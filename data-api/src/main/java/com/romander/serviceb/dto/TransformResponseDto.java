package com.romander.serviceb.dto;

import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class TransformResponseDto {
    private String inputText;
    private String outputText;
    private LocalDateTime createdAt;
}
