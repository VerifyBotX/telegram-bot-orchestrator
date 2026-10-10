package com.josmig.telegram_bot_orchestrator.verifyBot.client;

import com.josmig.telegram_bot_orchestrator.config.BotConfiguration;
import com.josmig.telegram_bot_orchestrator.verifyBot.exception.NewsVerificationException;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpProcessorReqDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
@RequiredArgsConstructor
public class NewsVerificationClient {

  private final BotConfiguration botConfiguration;
  private final RestTemplate restTemplate;

  public Boolean verifyNews(String news) {
    try {
      return restTemplate.postForObject(
        botConfiguration.getNewsVerificationUrl(),
        new NlpProcessorReqDTO(news),
        Boolean.class
      );
    } catch (RestClientException e) {
      log.error("Error al consumir la API de verificación de noticias", e);

      throw new NewsVerificationException(
        "No se pudo completar la verificación de la noticia", e
      );
    }
  }
}