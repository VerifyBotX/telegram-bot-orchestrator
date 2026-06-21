package com.josmig.telegram_bot_orchestrator.verifyBot.model.records;

import java.util.Optional;

public record SurveyProgressDTO(
  boolean completed,
  Optional<String> nextQuestionText
) {
  public static SurveyProgressDTO next(String questionText) {
    return new SurveyProgressDTO(false, Optional.of(questionText));
  }

  public static SurveyProgressDTO finished() {
    return new SurveyProgressDTO(true, Optional.empty());
  }
}