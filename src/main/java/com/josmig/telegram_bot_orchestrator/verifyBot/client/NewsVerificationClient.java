package com.josmig.telegram_bot_orchestrator.verifyBot.client;

import com.josmig.telegram_bot_orchestrator.config.BotConfiguration;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpProcessorReqDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.NlpWrapperDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
@RequiredArgsConstructor
public class NewsVerificationClient {

  private final BotConfiguration botConfiguration;
  private final RestTemplate restTemplate;

  public NlpWrapperDTO verifyNews(String news) {
    try {
      NlpWrapperDTO response = restTemplate.postForObject(
        botConfiguration.getNewsVerificationUrl(),
        new NlpProcessorReqDTO(news),
        NlpWrapperDTO.class
      );

      if (response == null) {
        throw new IllegalStateException(
                "El servicio de verificacion no devolvio respuesta"
        );
      }

      if (Boolean.TRUE.equals(response.getEsPoliticaPeruana())
              && response.getResult() == null) {
        throw new IllegalStateException(
                "El servicio de verificacion no devolvio resultado"
        );
      }
      return response;
    } catch (Exception e) {
      log.info("Ocurrio un error al verificar la noticia " + e.getMessage());
      throw new RuntimeException(e);
    }
  }
}
