package com.josmig.telegram_bot_orchestrator.verifyBot.model.records;

import java.util.Optional;

public record QuizProgressDTO(
  boolean answerCorrect,
  boolean completed,
  int scoreCorrect,
  int totalQuestions,
  Optional<QuizQuestionDTO> nextQuestion
) {

  public static QuizProgressDTO next(
    boolean answerCorrect,
    int scoreCorrect,
    int totalQuestions,
    QuizQuestionDTO nextQuestion
  ) {
    return new QuizProgressDTO(
      answerCorrect,
      false,
      scoreCorrect,
      totalQuestions,
      Optional.of(nextQuestion)
    );
  }

  public static QuizProgressDTO finished(
    boolean answerCorrect,
    int scoreCorrect,
    int totalQuestions
  ) {
    return new QuizProgressDTO(
      answerCorrect,
      true,
      scoreCorrect,
      totalQuestions,
      Optional.empty()
    );
  }
}
