package com.josmig.telegram_bot_orchestrator.verifyBot.service.impl;

import com.josmig.telegram_bot_orchestrator.verifyBot.client.NewsVerificationClient;
import com.josmig.telegram_bot_orchestrator.verifyBot.model.enums.VerificationResult;
import com.josmig.telegram_bot_orchestrator.verifyBot.service.NewsVerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NewsVerificationServiceImpl implements NewsVerificationService {

  private final NewsVerificationClient newsVerificationClient;

  @Override
  public VerificationResult verify(String news) {
    return newsVerificationClient.verifyNews(news)
      ? VerificationResult.REAL
      : VerificationResult.FAKE;
  }
}