package com.romander.servicea.controller;

import com.romander.servicea.dto.process.ProcessingTextRequestDto;
import com.romander.servicea.dto.process.ProcessingResponseDto;
import com.romander.servicea.service.ProcessingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/process")
@RequiredArgsConstructor
public class ProcessingController {
    private final ProcessingService processingService;

    @PostMapping
    public ProcessingResponseDto process(@RequestBody @Valid ProcessingTextRequestDto processingRequestDto) {
        return processingService.callServiceB(processingRequestDto);
    }
}
