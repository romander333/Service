package com.romander.servicea.service;

import com.romander.servicea.dto.process.ProcessingRequestDto;
import com.romander.servicea.dto.process.ProcessingResponseDto;
import com.romander.servicea.dto.process.ProcessingTextRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.springframework.http.HttpHeaders.AUTHORIZATION;

@Service
public class ServiceBClient {
    private static final String BEARER_PREFIX = "Bearer ";
    private final String internalToken;
    private final WebClient webClient;

    public ServiceBClient(@Value("${internal.token}") String internalToken, WebClient webClient) {
        this.internalToken = internalToken;
        this.webClient = webClient;
    }

    public ProcessingRequestDto callService(ProcessingTextRequestDto requestDto) {
        return webClient.post()
                .uri("/api/transform")
                .header(AUTHORIZATION, BEARER_PREFIX + internalToken)
                .bodyValue(requestDto)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Invalid token or bad request")))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("Internal B-server error")))
                .bodyToMono(ProcessingRequestDto.class)
                .block();
    }
}
