package com.josmig.telegram_bot_orchestrator.verifyBot.client;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.josmig.telegram_bot_orchestrator.config.BotConfiguration;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpProcessorReqDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpWrapperDTO;
import java.nio.charset.StandardCharsets;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class NewsVerificationClient {

  private final BotConfiguration botConfiguration;
  private final RestTemplate restTemplate;
  private final ObjectMapper objectMapper;

  public NlpWrapperDTO verifyNews(String news) {
    NlpProcessorReqDTO requestDTO = new NlpProcessorReqDTO(news);

    String jsonBody = serializeRequest(requestDTO);

    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    headers.setAccept(List.of(MediaType.APPLICATION_JSON));
    headers.setContentLength(
            jsonBody.getBytes(StandardCharsets.UTF_8).length
    );

    HttpEntity<String> request = new HttpEntity<>(jsonBody, headers);

    System.out.println("URL: " + botConfiguration.getNewsVerificationUrl());
    System.out.println("JSON enviado: " + jsonBody);

    NlpWrapperDTO response = restTemplate.postForObject(
            botConfiguration.getNewsVerificationUrl(),
            request,
            NlpWrapperDTO.class
    );

    if (response == null || response.getResult() == null) {
      throw new IllegalStateException(
              "El servicio de verificacion no devolvio resultado"
      );
    }

    return response;
  }

  private String serializeRequest(NlpProcessorReqDTO requestDTO) {
    try {
      return objectMapper.writeValueAsString(requestDTO);
    } catch (JsonProcessingException exception) {
      throw new IllegalStateException(
              "No se pudo convertir la solicitud de verificacion a JSON",
              exception
      );
    }
  }
}
