package com.josmig.telegram_bot_orchestrator.verifyBot.service;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.QuizProgressDTO;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.records.QuizQuestionDTO;
import org.telegram.telegrambots.meta.api.methods.PartialBotApiMethod;

import java.io.Serializable;
import java.util.List;

public interface IQuizService {
  QuizQuestionDTO startQuiz(Long telegramId, int totalQuestions);
  QuizProgressDTO submitAnswer(Long telegramId, Long newsId, boolean userAnswer);
}
