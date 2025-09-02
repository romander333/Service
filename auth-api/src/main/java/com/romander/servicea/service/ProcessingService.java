package com.romander.servicea.service;

import com.romander.servicea.dto.process.ProcessingRequestDto;
import com.romander.servicea.dto.process.ProcessingTextRequestDto;
import com.romander.servicea.dto.process.ProcessingResponseDto;
import com.romander.servicea.mapper.ProcessingMapper;
import com.romander.servicea.model.ProcessingLog;
import com.romander.servicea.model.User;
import com.romander.servicea.repository.ProcessingLogRepository;
import com.romander.servicea.security.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class ProcessingService {
    private final ServiceBClient serviceBClient;
    private final AuthenticationService authenticationService;
    private final ProcessingLogRepository processingLogRepository;
    private final ProcessingMapper processingMapper;

    public ProcessingResponseDto callServiceB(ProcessingTextRequestDto requestDto) {
        User user = authenticationService.getCurrentUser();
        ProcessingRequestDto responseDto = serviceBClient.callService(requestDto);
        ProcessingLog processingLog = new ProcessingLog();
        processingLog.setUser(user);
        processingLog.setInputText(responseDto.getInputText());
        processingLog.setOutputText(responseDto.getOutputText());
        processingLog.setCreatedAt(responseDto.getCreatedAt());
        ProcessingLog savedProcessing = processingLogRepository.save(processingLog);
        return processingMapper.toDto(savedProcessing);
    }
}
