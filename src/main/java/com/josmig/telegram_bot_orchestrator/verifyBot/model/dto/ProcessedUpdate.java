package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.UpdateType;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProcessedUpdate {
  private Long chatId;
  private Long userId;
  private String username;
  private String text;
  private String fileId;
  private UpdateType type;
  private String callbackData;
}