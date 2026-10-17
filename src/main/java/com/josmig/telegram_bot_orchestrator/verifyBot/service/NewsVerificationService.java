package com.josmig.telegram_bot_orchestrator.verifyBot.service;

import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.VerificationResult;

public interface NewsVerificationService {
  VerificationResult verify(String news);
}