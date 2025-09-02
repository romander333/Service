package com.romander.servicea.mapper;

import com.romander.servicea.config.MapperConfig;
import com.romander.servicea.dto.user.SignUpRequestDto;
import com.romander.servicea.dto.user.UserResponseDto;
import com.romander.servicea.model.User;
import org.mapstruct.Mapper;

@Mapper(config = MapperConfig.class)
public interface UserMapper {
    User toModel(SignUpRequestDto requestDto);

    UserResponseDto toDto(User user);

}
