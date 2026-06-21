package com.josmig.telegram_bot_orchestrator.verifyBot.model.records;

public record QuizQuestionDTO(
  Long newsId,
  String title,
  String content,
  int questionNumber,
  int totalQuestions
) {
}
