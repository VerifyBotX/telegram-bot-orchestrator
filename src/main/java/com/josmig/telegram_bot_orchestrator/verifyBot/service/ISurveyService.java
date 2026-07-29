package com.josmig.telegram_bot_orchestrator.verifyBot.service;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.dto.SurveyProgressDTO;

public interface ISurveyService {
  String startSurvey(Long telegramId);
  SurveyProgressDTO saveAnswer(Long telegramId, short answerValue);
}
