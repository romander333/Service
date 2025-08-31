package com.romander.servicea.controller;

import com.romander.servicea.dto.SignInRequestDto;
import com.romander.servicea.dto.SignInResponseDto;
import com.romander.servicea.dto.SignUpRequestDto;
import com.romander.servicea.dto.UserResponseDto;
import com.romander.servicea.security.AuthenticationService;
import com.romander.servicea.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationService authenticationService;

    public AuthController(UserService userService, AuthenticationService authenticationService) {
        this.userService = userService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto register(@RequestBody @Valid SignUpRequestDto requestDto) {
        return userService.register(requestDto);
    }

    @PostMapping
    public SignInResponseDto login(@RequestBody @Valid SignInRequestDto requestDto) {
        return authenticationService.authenticate(requestDto);
    }
}
