package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TelegramFileResponseDTO {
  private boolean ok;
  private TelegramFileResult result;

  @Getter
  @Setter
  public static class TelegramFileResult {
    @JsonProperty("file_path")
    private String filePath;
  }
}
