package com.romander.serviceb.controller;

import com.romander.serviceb.dto.TransformRequestDto;
import com.romander.serviceb.dto.TransformResponseDto;
import com.romander.serviceb.service.TransformService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transform")
@RequiredArgsConstructor
public class TransformController {
    private final TransformService transformService;

    @PostMapping
    public TransformResponseDto transform(@RequestBody @Valid TransformRequestDto requestDto) {

        return transformService.reverseText(requestDto);
    }

}
