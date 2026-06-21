package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

import java.util.Optional;

public record QuizProgressDTO(
  boolean answerCorrect,
  boolean completed,
  int scoreCorrect,
  int totalQuestions,
  Optional<QuizQuestionDTO> nextQuestion
) {
}
