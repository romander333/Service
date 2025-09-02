package com.romander.servicea.dto.process;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class ProcessingTextRequestDto {
    @NotBlank
    private String inputText;
}
