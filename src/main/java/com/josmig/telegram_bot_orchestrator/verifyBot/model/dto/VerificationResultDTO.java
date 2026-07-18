package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

public record VerificationResultDTO(
  String analyzedText,
  NlpWrapperDTO nlpResponse,
  boolean realNews
) {
}
