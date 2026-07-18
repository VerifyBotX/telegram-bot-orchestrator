package com.josmig.telegram_bot_orchestrator.verifyBot.client;

import com.josmig.telegram_bot_orchestrator.config.BotConfiguration;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.TelegramFileResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
public class TelegramFileClient {

  private static final String TELEGRAM_API_URL = "https://api.telegram.org";

  private final BotConfiguration botConfiguration;
  private final RestTemplate restTemplate;

  public byte[] downloadFile(String fileId) {
    TelegramFileResponseDTO fileResponse = restTemplate.getForObject(
      TELEGRAM_API_URL + "/bot{token}/getFile?file_id={fileId}",
      TelegramFileResponseDTO.class,
      botConfiguration.getToken(),
      fileId
    );

    if (fileResponse == null || !fileResponse.isOk() || fileResponse.getResult() == null) {
      throw new IllegalStateException("No se pudo obtener el archivo desde Telegram");
    }

    String filePath = fileResponse.getResult().getFilePath();
    byte[] bytes = restTemplate.getForObject(
      TELEGRAM_API_URL + "/file/bot" + botConfiguration.getToken() + "/" + filePath,
      byte[].class
    );

    if (bytes == null || bytes.length == 0) {
      throw new IllegalStateException("El archivo descargado desde Telegram esta vacio");
    }
    return bytes;
  }
}
