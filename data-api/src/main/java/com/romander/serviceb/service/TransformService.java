package com.romander.serviceb.service;

import com.romander.serviceb.dto.TransformRequestDto;
import com.romander.serviceb.dto.TransformResponseDto;

public interface TransformService {
    TransformResponseDto reverseText(TransformRequestDto requestDto);
}
