package com.josmig.telegram_bot_orchestrator.verifyBot.service;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.QuizProgressDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.QuizQuestionDTO;

public interface IQuizService {
  QuizQuestionDTO startQuiz(Long telegramId);
  QuizProgressDTO submitAnswer(Long telegramId, Long newsId, boolean userAnswer);
}
