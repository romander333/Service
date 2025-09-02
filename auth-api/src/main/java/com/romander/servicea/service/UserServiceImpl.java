package com.romander.servicea.service;

import com.romander.servicea.dto.user.SignUpRequestDto;
import com.romander.servicea.dto.user.UserResponseDto;
import com.romander.servicea.exception.EntityNotFoundException;
import com.romander.servicea.mapper.UserMapper;
import com.romander.servicea.model.User;
import com.romander.servicea.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;

    @Override
    public UserResponseDto register(SignUpRequestDto requestDto) {
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new EntityNotFoundException("Email already exists by that email: "
                    + requestDto.getEmail());
        }
        User user = userMapper.toModel(requestDto);
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        User savedUser = userRepository.save(user);
        return userMapper.toDto(savedUser);
    }
}
