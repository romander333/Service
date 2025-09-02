package com.romander.servicea.service;

import com.romander.servicea.dto.user.SignUpRequestDto;
import com.romander.servicea.dto.user.UserResponseDto;

public interface UserService {
    UserResponseDto register(SignUpRequestDto requestDto);
}
