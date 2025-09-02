package com.romander.servicea.controller;

import com.romander.servicea.dto.user.SignInRequestDto;
import com.romander.servicea.dto.user.SignInResponseDto;
import com.romander.servicea.dto.user.SignUpRequestDto;
import com.romander.servicea.dto.user.UserResponseDto;
import com.romander.servicea.security.AuthenticationService;
import com.romander.servicea.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto register(@RequestBody @Valid SignUpRequestDto requestDto) {
        return userService.register(requestDto);
    }

    @PostMapping("/login")
    public SignInResponseDto login(@RequestBody @Valid SignInRequestDto requestDto) {
        return authenticationService.authenticate(requestDto);
    }
}
