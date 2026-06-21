package com.josmig.telegram_bot_orchestrator.verifyBot.model.dto;

public interface IQuizService {

  QuizQuestionDTO startQuiz(
    Long telegramId,
    int totalQuestions
  );

  QuizProgressDTO submitAnswer(
    Long telegramId,
    Long newsId,
    boolean userAnswer
  );
}
