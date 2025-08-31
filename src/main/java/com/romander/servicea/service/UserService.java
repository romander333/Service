package com.romander.servicea.service;

import com.romander.servicea.dto.SignUpRequestDto;
import com.romander.servicea.dto.UserResponseDto;

public interface UserService {
    UserResponseDto register(SignUpRequestDto requestDto);
}
