package com.romander.servicea.mapper;

import com.romander.servicea.config.MapperConfig;
import com.romander.servicea.dto.process.ProcessingRequestDto;
import com.romander.servicea.dto.process.ProcessingResponseDto;
import com.romander.servicea.model.ProcessingLog;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(config = MapperConfig.class)
public interface ProcessingMapper {
    ProcessingLog toModel(ProcessingRequestDto requestDto);

    @Mapping(target = "userId", source = "user.id")
    ProcessingResponseDto toDto(ProcessingLog processingLog);
}
