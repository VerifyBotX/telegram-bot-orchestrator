package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class NlpWrapperDTO {
  private NlpProcessorResDTO result;
}