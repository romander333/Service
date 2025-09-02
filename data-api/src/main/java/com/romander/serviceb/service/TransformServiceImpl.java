package com.romander.serviceb.service;

import com.romander.serviceb.dto.TransformRequestDto;
import com.romander.serviceb.dto.TransformResponseDto;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import org.springframework.stereotype.Service;

@Service
public class TransformServiceImpl implements TransformService {
    @Override
    public TransformResponseDto reverseText(TransformRequestDto requestDto) {
        StringBuilder inputText = new StringBuilder(requestDto.getInputText());
        String reverse = inputText.reverse().toString();
        return new TransformResponseDto()
                .setInputText(requestDto.getInputText())
                .setOutputText(reverse)
                .setCreatedAt(ZonedDateTime.now(ZoneId.of("Europe/Kiev")).toLocalDateTime());
    }
}
